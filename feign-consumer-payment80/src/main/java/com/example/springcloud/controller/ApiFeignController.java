package com.example.springcloud.controller;

import com.example.springcloud.service.BingSearchFeignService;
import javax.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author: Rimec
 * @Description:
 * @CreateTime: 2025-08-30 22:39
 */
@Slf4j
@RestController
public class ApiFeignController {

    @Resource
    private BingSearchFeignService bingSearchFeignService;


    @GetMapping("/api/bingSearch")
    public String bingSearch(@RequestParam("q") String q) {
        return bingSearchFeignService.bingSearch(q);
    }
}
