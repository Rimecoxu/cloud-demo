package com.example.springcloud.lb;

import java.util.List;
import org.springframework.cloud.client.ServiceInstance;

/**
 * Author : Rimeco
 * Date   : 2022-04-02 15:09
 * Description: 自定义负载均衡接口
 */
public interface LoadBalancer {

    /**
     * 获取服务中的所有实例
     *
     * @param serviceInstanceList
     * @return
     */
    ServiceInstance instances(List<ServiceInstance> serviceInstanceList);


}
