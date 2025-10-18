package com.example.springcloud;

import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;

@Slf4j
@SpringBootTest
class FeignConsumerPayment80ApplicationTests {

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

}
