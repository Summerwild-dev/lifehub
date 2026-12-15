package com.lifehub.service;

import com.lifehub.dto.Result;
import com.lifehub.entity.VoucherOrder;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 虎哥
 * @since 2021-12-22
 */
public interface IVoucherOrderService extends IService<VoucherOrder> {

    Result killVoucher(Long voucherId);


    void handleVoucherOrder(VoucherOrder order);
}
