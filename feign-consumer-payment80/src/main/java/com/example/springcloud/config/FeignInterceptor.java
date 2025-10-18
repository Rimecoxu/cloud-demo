package com.example.springcloud.config;

import cn.hutool.core.lang.UUID;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import lombok.extern.slf4j.Slf4j;

/**
 * @Author: Rimec
 * @Description:
 * @CreateTime: 2025-08-30 23:45
 */
@Slf4j
public class FeignInterceptor implements RequestInterceptor {
    @Override
    public void apply(RequestTemplate requestTemplate) {
        log.info("feign拦截器========>");
        requestTemplate.header("token", UUID.fastUUID().toString());
    }
}
