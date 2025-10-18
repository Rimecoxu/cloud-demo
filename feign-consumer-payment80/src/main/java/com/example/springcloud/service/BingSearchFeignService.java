package com.example.springcloud.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 测试调用第三方api,使用@FeignClient的url
 */
@Service
@FeignClient(value = "bing-search-provider", url = "https://cn.bing.com")
public interface BingSearchFeignService {

    @GetMapping(value = "/search")
    String bingSearch(@RequestParam("q") String q);
}
