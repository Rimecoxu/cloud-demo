package com.example.springcloud.domain;

import lombok.Data;

/**
 * Author : Rimeco
 * Date   : 2022-04-22 17:04
 * Description:
 */
@Data
public class Storage {

    private Long id;

    /**
     * 产品id
     */
    private Long productId;

    /**
     * 总库存
     */
    private Integer total;

    /**
     * 已用库存
     */
    private Integer used;

    /**
     * 剩余库存
     */
    private Integer residue;
}
