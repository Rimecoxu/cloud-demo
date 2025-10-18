package com.example.springcloud;

import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;

@Slf4j
@SpringBootTest
class CloudalibabaConsumerNacosOrder83ApplicationTests {

    @Autowired
    private DiscoveryClient discoveryClient;

    @Test
    void contextLoads() {
        List<String> services = discoveryClient.getServices();
        services.forEach(service -> {
            List<ServiceInstance> instances = discoveryClient.getInstances(service);
            log.info("获取所有注册服务: {}", service);
            for (ServiceInstance instance : instances) {
                log.info("获取实例id:{},主机地址:{},端口号:{},访问地址:{}", instance.getInstanceId(), instance.getHost(), instance.getPort(), instance.getUri());
            }
        });
    }

    @Autowired
    LoadBalancerClient loadBalancerClient;

    @Test
    public void getPayment() {
        for (int i = 0; i < 4; i++) {
            ServiceInstance serviceInstance = loadBalancerClient.choose("nacos-payment-provider");
            log.info("port:{}", serviceInstance.getPort());
        }

    }

}
