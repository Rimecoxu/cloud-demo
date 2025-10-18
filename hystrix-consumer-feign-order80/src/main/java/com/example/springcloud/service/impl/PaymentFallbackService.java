package com.example.springcloud.service.impl;

import com.example.springcloud.service.PaymentHystrixService;
import org.springframework.stereotype.Service;

/**
 * Author : Rimeco
 * Date   : 2022-04-05 20:53
 * Description:
 */
@Service
public class PaymentFallbackService implements PaymentHystrixService {


    @Override
    public String paymentInfo_OK(Integer id) {
        return "paymentInfo_OK暂不提供服务！！";
    }

    @Override
    public String paymentInfo_TimeOut(Integer id) {
        return "paymentInfo_TimeOut服务超时!!!";
    }
}
