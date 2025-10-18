package com.example.springcloud.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.example.springcloud.entity.CommonResult;
import com.example.springcloud.entity.Payment;
import com.example.springcloud.handler.CustomBlockingHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Author : Rimeco
 * Date   : 2022-04-19 21:43
 * Description:
 */
@RestController
public class RateLimitController {

    @GetMapping("/byResource")
    @SentinelResource(value = "byResource", blockHandler = "handleException")
    public CommonResult byResource() {
        return new CommonResult(200, "按资源名称限流测试OK", new Payment(2020L, "serial001"));
    }

    public CommonResult handleException(BlockException exception) {
        return new CommonResult(444, exception.getClass().getCanonicalName() + "\t 服务不可用", null);
    }


    @GetMapping("/rateLimit/byUrl")
    @SentinelResource(value = "byUrl")
    public CommonResult byUrl() {
        return new CommonResult(200, "按url限流测试OK", new Payment(2020L, "serial002"));
    }

    /**
     * 使用自定义限流规则类
     * blockHandlerClass ： 限流规则类
     * blockHandler     ：限流规则处理方法
     *
     * @return
     */
    @GetMapping("/custom/block")
    @SentinelResource(value = "customBlock", blockHandlerClass = CustomBlockingHandler.class, blockHandler = "handleException")
    public CommonResult customBlockHandler() {
        return new CommonResult(200, "按自定义限流处理", new Payment(1010L, "哈哈哈哈哈"));
    }

}
