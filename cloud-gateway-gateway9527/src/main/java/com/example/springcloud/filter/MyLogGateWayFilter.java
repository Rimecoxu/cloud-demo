package com.example.springcloud.filter;

import java.util.Date;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/**
 * Author : Rimeco
 * Date   : 2022-04-08 16:38
 * Description:
 */
@Component
public class MyLogGateWayFilter implements GlobalFilter, Ordered {

    /**
     * 过滤方法
     *
     * @param exchange
     * @param chain
     * @return
     */
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        System.out.println("TIME: " + new Date() + "执行了全局过滤器【MyLogGateWayFilter】");
//        获取第一个参数的值进行判断
        String username = exchange.getRequest().getQueryParams().getFirst("username");
        if (username == null) {
            System.out.println("username 为空!,请重新输入.");
//            返回响应状态码
            exchange.getResponse().setStatusCode(HttpStatus.NOT_ACCEPTABLE);
            return exchange.getResponse().setComplete();
        }
//        交给下一个过滤器
        return chain.filter(exchange);
    }


    /**
     * 启动顺序为第一位（这样才能拦截请求）
     *
     * @return
     */
    @Override
    public int getOrder() {
        return 0;
    }
}
