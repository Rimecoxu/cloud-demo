package com.example.springcloud.controller;

import com.example.springcloud.service.PaymentHystrixService;
import javax.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * Author : Rimeco
 * Date   : 2022-04-04 19:25
 * Description:
 */
@RestController
@Slf4j
//@DefaultProperties(defaultFallback = "payment_Global_FallBackHandler",commandProperties = {
//        @HystrixProperty(name = "execution.isolation.thread.timeoutInMilliseconds",value = "1500")
//})
public class OrderHystirxController {

    @Resource
    private PaymentHystrixService paymentHystrixService;

    @GetMapping("/consumer/payment/hystrix/ok/{id}")
    public String paymentInfo_OK(@PathVariable("id") Integer id) {
        String result = paymentHystrixService.paymentInfo_OK(id);
        return result;
    }


    @GetMapping("/consumer/payment/hystrix/time/out/{id}")
//    @HystrixCommand(fallbackMethod = "paymentInfo_TimeOut_FallBackHandler",commandProperties = {
//            @HystrixProperty(name = "execution.isolation.thread.timeoutInMilliseconds",value = "1500")
//    })
//    @HystrixCommand
    public String paymentInfo_TimeOut(@PathVariable("id") Integer id) {
        String result = paymentHystrixService.paymentInfo_TimeOut(id);
        return result;
    }

    public String paymentInfo_TimeOut_FallBackHandler(@PathVariable("id") Integer id) {
        return "支付系统忙碌或程序运行出错请检查!!!";
    }


    public String payment_Global_FallBackHandler() {
        return "全局异常信息处理。。。";
    }


}
