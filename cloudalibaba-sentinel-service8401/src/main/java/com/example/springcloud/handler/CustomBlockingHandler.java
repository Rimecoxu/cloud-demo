package com.example.springcloud.handler;

import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.example.springcloud.entity.CommonResult;

/**
 * Author : Rimeco
 * Date   : 2022-04-20 16:13
 * Description: 自定义兜底处理方法
 */
public class CustomBlockingHandler {

    public static CommonResult handleException(BlockException blockException) {
        return new CommonResult(500, "自定义兜底处理方法", null);
    }


}
