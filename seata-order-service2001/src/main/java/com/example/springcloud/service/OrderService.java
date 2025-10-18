package com.example.springcloud.service;

import com.example.springcloud.domain.Order;

/**
 * Author : Rimeco
 * Date   : 2022-04-21 21:44
 * Description:
 */
public interface OrderService {

    /**
     * 创建订单
     *
     * @param order
     */
    void create(Order order);

}
