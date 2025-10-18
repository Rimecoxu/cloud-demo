package com.example.springcloud.service.impl;

import com.example.springcloud.dao.OrderDao;
import com.example.springcloud.domain.Order;
import com.example.springcloud.service.AccountService;
import com.example.springcloud.service.OrderService;
import com.example.springcloud.service.StorageService;
import io.seata.spring.annotation.GlobalTransactional;
import javax.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Author : Rimeco
 * Date   : 2022-04-21 21:45
 * Description:
 */
@Service
@Slf4j
public class OrderServiceImpl implements OrderService {

    @Resource
    private OrderDao orderDao;

    @Resource
    private StorageService storageService;

    @Resource
    private AccountService accountService;


    @GlobalTransactional(name = "seata-create-order", rollbackFor = Exception.class)
    @Override
    public void create(Order order) {
        log.info("------>开始创建订单");
        orderDao.create(order);
        log.info("-------->订单状态已修改为0");

        log.info("------>开始修改商品库存");
        storageService.decreaseStock(order.getProductId(), order.getCount());
        log.info("------->商品库存修改完成");

        log.info("------>开始修改账户余额");
        accountService.decreaseAccount(order.getUserId(), order.getMoney());
        log.info("------>账户余额修改完成");

        log.info("------->修改结束订单状态");
        orderDao.update(order.getUserId(), order.getProductId());
        log.info("-------->订单状态已修改为1");
    }
}
