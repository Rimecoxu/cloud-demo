package com.example.springcloud.dao;

import org.apache.ibatis.annotations.Param;

/**
 * Author : Rimeco
 * Date   : 2022-04-22 17:04
 * Description:
 */
public interface StorageDao {


    /**
     * 修改库存
     *
     * @param productId
     * @param count
     */
    void decreaseStock(@Param("productId") Long productId, @Param("count") Integer count);


}
