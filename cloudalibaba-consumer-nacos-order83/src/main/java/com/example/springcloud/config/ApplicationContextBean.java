package com.example.springcloud.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * Author : Rimeco
 * Date   : 2022-04-14 16:31
 * Description:  开启Ribbon负载均衡配置
 */
@Configuration
public class ApplicationContextBean {

    @Bean
    @LoadBalanced // 基于注解的负载均衡
    public RestTemplate getRestTemplate() {
        return new RestTemplate();
    }
}
