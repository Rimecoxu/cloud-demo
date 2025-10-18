package com.example.springcloud.service.impl;

import com.example.springcloud.dao.StorageDao;
import com.example.springcloud.service.StorageService;
import javax.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Author : Rimeco
 * Date   : 2022-04-22 17:19
 * Description:
 */
@Service
@Slf4j
public class StorageServiceImpl implements StorageService {

    @Resource
    private StorageDao storageDao;

    @Override
    public void decreaseStock(Long productId, Integer count) {
        log.info("------>开始扣减库存");
        log.info("商品Id:{},数量:{}", productId, count);
        storageDao.decreaseStock(productId, count);
        log.info("------>扣减完成！***商品Id：{}***扣减数量：{}", productId, count);
    }

}
