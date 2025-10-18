package com.example.springcloud.service;

import com.example.springcloud.entity.Payment;
import org.apache.ibatis.annotations.Param;

/**
 * (Payment)表服务接口
 *
 * @author makejava
 * @since 2022-03-27 17:52:41
 */
public interface PaymentService {

    /**
     * 添加记录到payment表
     *
     * @param payment
     * @return
     */
    int create(Payment payment);

    /**
     * 根据id查询payment表中数据
     *
     * @param id
     * @return
     */
    Payment selectPaymentById(@Param("id") Long id);


}
