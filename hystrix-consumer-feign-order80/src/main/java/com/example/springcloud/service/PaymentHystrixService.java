package com.example.springcloud.service;

import com.example.springcloud.service.impl.PaymentFallbackService;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;


/**
 * Author : Rimeco
 * Date   : 2022-04-04 19:16
 * Description:
 */
@Component
@FeignClient(value = "HYSTRIX-PROVIDER-PAYMENT", fallback = PaymentFallbackService.class)
public interface PaymentHystrixService {


    /**
     * 正常访问服务
     *
     * @param id
     * @return
     */
    @RequestMapping(value = "/payment/hystrix/ok/{id}", method = RequestMethod.GET)
    String paymentInfo_OK(@PathVariable("id") Integer id);


    /**
     * 延时访问服务，模拟处理复杂内容情况
     *
     * @param id
     * @return
     */
    @RequestMapping(value = "/payment/hystrix/time/out/{id}", method = RequestMethod.GET)
    String paymentInfo_TimeOut(@PathVariable("id") Integer id);

}
