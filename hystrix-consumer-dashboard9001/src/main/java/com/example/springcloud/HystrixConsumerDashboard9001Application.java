package com.example.springcloud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.hystrix.dashboard.EnableHystrixDashboard;

@SpringBootApplication
@EnableHystrixDashboard
public class HystrixConsumerDashboard9001Application {

    public static void main(String[] args) {
        SpringApplication.run(HystrixConsumerDashboard9001Application.class, args);
    }

}
