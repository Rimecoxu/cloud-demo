package com.example.springcloud.controller;

import com.example.springcloud.service.PaymentFeignService;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * Author : Rimeco
 * Date   : 2022-04-02 20:21
 * Description: 测试OpenFeign
 */
@Slf4j
@RestController
public class OpenFeignController {

    @Resource
    private PaymentFeignService paymentFeignService;


    @GetMapping("/feign/getPayment/{id}")
    public String getPayment(@PathVariable("id") Integer id, HttpServletRequest request) {
        String token = request.getHeader("token");
        log.info("v1token==================》: {}", token);
        return paymentFeignService.getPayment(id);
    }


}
