package com.example.springcloud.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Author : Rimeco
 * Date   : 2022-04-21 21:48
 * Description:
 */
@FeignClient(value = "seata-storage-service")
public interface StorageService {

    @GetMapping("/storage/decrease")
    void decreaseStock(@RequestParam("productId") Long productId, @RequestParam("count") Integer count);

}
