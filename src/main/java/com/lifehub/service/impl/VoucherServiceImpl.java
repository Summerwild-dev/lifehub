package com.lifehub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lifehub.dto.Result;
import com.lifehub.entity.Voucher;
import com.lifehub.mapper.VoucherMapper;
import com.lifehub.entity.SeckillVoucher;
import com.lifehub.service.ISeckillVoucherService;
import com.lifehub.service.IVoucherService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 虎哥
 * @since 2021-12-22
 */
@Service
public class VoucherServiceImpl extends ServiceImpl<VoucherMapper, Voucher> implements IVoucherService {


    @Override
    public Result queryVoucherOfShop(Long shopId) {
        // 查询优惠券信息
        List<Voucher> vouchers = getBaseMapper().queryVoucherOfShop(shopId);
        // 返回结果
        return Result.ok(vouchers);
    }


}
