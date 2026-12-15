# LifeHub — 本地生活服务平台

LifeHub 是一个本地生活服务平台。用户可以查找附近商户、浏览探店笔记、关注作者和参与优惠券秒杀。

## 技术栈

`Java 11` `Spring Boot` `MyBatis-Plus` `MySQL` `Redis` `Kafka` `Lua` `Nginx` `JMeter`

## 核心功能与技术亮点

- **附近商户**　使用 Redis GEO 按位置和商户分类检索附近门店，再从 MySQL 查询商户详情。
- **关注动态**　发布探店笔记时，将笔记 ID 写入粉丝的 Redis Sorted Set，按时间滚动分页读取关注动态。
- **商户缓存**　商户详情查询使用互斥锁，获得锁后再次检查缓存，减少热点缓存失效时对数据库的并发查询。缓存工具还提供空值缓存、逻辑过期和线程池异步重建方案。
- **负载均衡**　本地部署使用 Nginx 将请求分发给两个后端实例。

## 优惠券秒杀与异步下单

1. **校验抢购资格**　[Lua 脚本](src/main/resources/seckill_qualify.lua) 检查库存和用户购买记录，在同一次执行中预扣库存、记录购买用户，并把待发送订单写入 Redis Hash。
2. **发送订单消息**　[生产者](src/main/java/com/lifehub/kafka/KafkaProducer.java) 以订单 ID 为消息键发送到 Kafka，收到发送确认后删除对应的待发送记录。
3. **补偿未确认的消息**　发送失败或超时时，订单仍保留在 Redis 中。[补偿任务](src/main/java/com/lifehub/kafka/OrderRetryTask.java) 在上一轮结束 10 秒后再次扫描待发送记录并尝试重发。
4. **处理重复投递**　[订单服务](src/main/java/com/lifehub/service/impl/VoucherOrderServiceImpl.java) 按用户和优惠券查重，在事务中扣减数据库库存并保存订单。[消费者](src/main/java/com/lifehub/kafka/KafkaConsumer.java) 等待事务成功返回后手动确认消息。

接口返回订单 ID 时，订单可能仍在等待投递或入库。发送确认超时也可能导致重复投递，因此部署时需同时配置下方的订单联合唯一索引。

## 性能测试

使用 JMeter 对本地秒杀接口进行压测，记录的请求吞吐量为 **205.4 QPS**，测试期间未观察到库存超卖。该指标统计接口请求，订单由消费者异步写入 MySQL。

## 项目运行

1. 准备 Java 11、Maven、MySQL、Redis 和 Kafka。复现双实例部署还需配置 Nginx。
2. 准备与项目实体对应的 MySQL 表及测试数据。仓库未附带建表脚本。
3. 检查订单表是否已有覆盖用户 ID 和优惠券 ID 的联合唯一索引。若没有，先确认表中不存在重复订单，再执行以下语句。

   ```sql
   ALTER TABLE tb_voucher_order
     ADD UNIQUE KEY uk_user_voucher (user_id, voucher_id);
   ```

4. 在本地创建 `src/main/resources/application.yaml`，配置 MySQL、Redis 和 Kafka 连接。Kafka 消费者关闭自动提交，并设置 `spring.kafka.listener.ack-mode=manual`。确认主题 `seckill-order-v1` 可用。本地配置文件不提交到仓库。
5. 运行 [LifeHubApplication](src/main/java/com/lifehub/LifeHubApplication.java)。测试附近商户和秒杀前，先准备 Redis 中的商户 GEO 数据和活动库存。

## 项目说明

项目重点优化了商户查询和优惠券秒杀。商户查询通过 Redis 缓存减少对 MySQL 的访问。秒杀订单由 Kafka 异步处理，发送失败时由定时任务补发，重复投递时由消费端查重，避免重复扣减库存。
