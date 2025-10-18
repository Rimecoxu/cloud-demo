package com.example.springcloud.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Author : Rimeco
 * Date   : 22-3-27 17:55
 * Description:  CommonResult 是结果响应集合，是前端和后端交互的识别码
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CommonResult<T> {

    //    给前端的响应状态码
    private Integer code;
    //    响应信息
    private String message;
    //    响应数据
    private T data;

}
