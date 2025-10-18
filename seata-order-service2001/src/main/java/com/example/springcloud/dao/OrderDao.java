package com.example.springcloud.dao;

import com.example.springcloud.domain.Order;
import org.apache.ibatis.annotations.Param;

/**
 * Author : Rimeco
 * Date   : 2022-04-21 21:38
 * Description:
 */
public interface OrderDao {

    /**
     * 创建订单
     *
     * @param order
     */
    void create(Order order);


    /**
     * 修改订单状态
     *
     * @param userId
     * @param productId
     */
    void update(@Param("userId") Long userId, @Param("productId") Long productId);


}
