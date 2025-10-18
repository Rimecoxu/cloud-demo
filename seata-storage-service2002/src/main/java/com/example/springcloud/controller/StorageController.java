package com.example.springcloud.controller;

import com.example.springcloud.domain.CommonResult;
import com.example.springcloud.service.StorageService;
import javax.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Author : Rimeco
 * Date   : 2022-04-22 17:23
 * Description:
 */
@RestController
@Slf4j
public class StorageController {

    @Resource
    private StorageService storageService;

    @GetMapping("/storage/decrease")
    public CommonResult decreaseStock(Long productId, Integer count) {
        storageService.decreaseStock(productId, count);
        return new CommonResult(200, "库存扣减成功！", "商品编号：" + productId + "/t扣除数量：" + count);
    }
}
