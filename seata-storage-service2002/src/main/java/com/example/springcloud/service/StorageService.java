package com.example.springcloud.service;

/**
 * Author : Rimeco
 * Date   : 2022-04-22 17:19
 * Description:
 */
public interface StorageService {


    void decreaseStock(Long productId, Integer count);

}
