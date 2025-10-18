package com.example.springcloud.controller;

import javax.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * Author : Rimeco
 * Date   : 2022-04-14 16:04
 * Description:
 */
@Slf4j
@RestController
public class PaymentController {

    @Value("${server.port}")
    private String serverPort;

    @GetMapping(value = "/payment/nacos/{id}")
    public String getPayment(@PathVariable("id") Integer id, HttpServletRequest request) {
        String token = request.getHeader("token");
        log.info("v2token==================》: {}", token);
        return "serverPort: " + serverPort + "\t\t id: " + id;
    }
}
