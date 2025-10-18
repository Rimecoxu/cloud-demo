package com.example.springcloud.service;

import java.math.BigDecimal;

/**
 * Author : Rimeco
 * Date   : 2022-04-22 17:37
 * Description:
 */
public interface AccountService {

    void decreaseAccount(Long userId, BigDecimal money);

}
