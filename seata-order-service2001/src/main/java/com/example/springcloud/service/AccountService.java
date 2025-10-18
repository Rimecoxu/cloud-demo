package com.example.springcloud.service;

import java.math.BigDecimal;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Author : Rimeco
 * Date   : 2022-04-22 17:45
 * Description:
 */
@FeignClient(value = "seata-account-service")
public interface AccountService {

    @GetMapping("/account/decrease")
    void decreaseAccount(@RequestParam("userId") Long userId, @RequestParam("money") BigDecimal money);

}
