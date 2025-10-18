package com.example.springcloud.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Author : Rimeco
 * Date   : 2022-04-07 19:27
 * Description:
 */
@Configuration
public class GateWayConfig {

    /**
     * 第一个参数：route的id
     * 第二个参数：访问地址模式
     * 第三个参数：转发路径
     *
     * @param builder
     * @return https://weibo.com/sportschannel
     */
    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        RouteLocatorBuilder.Builder routes = builder.routes();
        routes.route("sportsNews", r -> r.path("/sportschannel").uri("https://weibo.com")).build();
        return routes.build();
    }
}
