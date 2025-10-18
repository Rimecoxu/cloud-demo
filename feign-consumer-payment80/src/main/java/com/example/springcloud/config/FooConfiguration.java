package com.example.springcloud.config;

import feign.Logger;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Author : Rimeco
 * Date   : 2022-04-03 21:15
 * Description:
 * <p>
 * NONE, 不记录（默认）。
 * <p>
 * BASIC, 只记录请求方法和 URL 以及响应状态码和执行时间。
 * <p>
 * HEADERS, 记录基本信息以及请求和响应标头。
 * <p>
 * FULL, 记录请求和响应的标头、正文和元数据。
 */
@Configuration
public class FooConfiguration {

    @Bean
    Logger.Level feignLoggerLevel() {
        return Logger.Level.FULL;
    }

}
