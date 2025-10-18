package com.example.springcloud.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * Author : Rimeco
 * Date   : 22-3-28 14:13
 * Description: 创建RestTemplate
 * <p>
 * RestTemplate提供了多种便捷访问远程Http服务的方法，是一种简单便捷的访问restful服务模板类，是Spring提供的用于访问Rest服务的客户端模板工具集
 */
@Configuration
public class ApplicationContextConfig {


    /**
     * @return
     * @Bean ： 在spring容器中创建RestTemplate组件对象
     * @LoadBalanced : 使用@LoadBalanced注解赋予RestTemplate负载均衡的能力,不然请求只会访问一台服务器提供者（port）
     */
    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

}
