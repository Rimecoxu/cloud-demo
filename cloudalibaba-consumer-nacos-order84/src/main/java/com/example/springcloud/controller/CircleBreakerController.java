package com.example.springcloud.controller;

import com.example.springcloud.entity.CommonResult;
import com.example.springcloud.entity.Payment;
import com.example.springcloud.service.PaymentService;
import javax.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * Author : Rimeco
 * Date   : 2022-04-20 16:50
 * Description:
 */
@RestController
@Slf4j
public class CircleBreakerController {

//    @Value("${service-url.nacos-user-service}")
//    private String SERVER_URL;
//
//    @Resource
//    private RestTemplate restTemplate;
//
//    @GetMapping("/consumer/paymentSQL/{id}")
//    @SentinelResource(value = "back",fallback = "fallBackHandler",blockHandler = "blockHandler",exceptionsToIgnore = IllegalArgumentException.class)
//    public CommonResult backHandler(@PathVariable("id") Long id){
//        CommonResult result = restTemplate.getForObject(SERVER_URL + "/paymentSQL/" + id, CommonResult.class);
//        if (id > 10){
//            throw new IllegalArgumentException("非法参数异常");
//        }else if (result.getData() == null){
//            throw new NullPointerException("空指针异常");
//        }
//        return result;
//    }
//
//    /**
//     * 配置fallback处理
//     * @param id
//     * @return
//     */
//    public CommonResult fallBackHandler(Long id,Throwable e){
//        return new CommonResult(505,"fallBack处理:" + e.getMessage(),null);
//    }
//
//    /**
//     * 配置blockHandler处理
//     * @param id
//     * @return
//     */
//    public CommonResult blockHandler(Long id, BlockException e){
//        return new CommonResult(505,"blockHandler:" + e.getMessage(),null);
//    }
//


    //==================OpenFeign
    @Resource
    private PaymentService paymentService;

    @GetMapping(value = "/consumer/openfeign/{id}")
    public CommonResult<Payment> paymentSQL(@PathVariable("id") Long id) {
        if (id == 4) {
            throw new RuntimeException("没有该id");
        }
        return paymentService.paymentSQL(id);
    }


}
