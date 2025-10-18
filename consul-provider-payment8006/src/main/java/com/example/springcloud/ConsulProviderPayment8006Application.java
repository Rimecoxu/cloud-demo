package com.example.springcloud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ConsulProviderPayment8006Application {

    public static void main(String[] args) {
        SpringApplication.run(ConsulProviderPayment8006Application.class, args);
    }

}
