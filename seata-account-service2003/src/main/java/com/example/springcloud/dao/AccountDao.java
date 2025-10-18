package com.example.springcloud.dao;

import java.math.BigDecimal;
import org.apache.ibatis.annotations.Param;

/**
 * Author : Rimeco
 * Date   : 2022-04-22 17:32
 * Description:
 */
public interface AccountDao {


    /**
     * 修改账户余额
     *
     * @param userId
     * @param
     */
    void decreaseAccount(@Param("userId") Long userId, @Param("money") BigDecimal money);

}
