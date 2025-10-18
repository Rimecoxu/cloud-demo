package com.example.springcloud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
// @EnableEurekaClient
@EnableFeignClients
@EnableDiscoveryClient
public class FeignConsumerPayment80Application {

    public static void main(String[] args) {
        SpringApplication.run(FeignConsumerPayment80Application.class, args);
    }

}
