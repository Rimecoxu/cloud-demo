package com.example.springcloud.controller;

import com.example.springcloud.entity.CommonResult;
import com.example.springcloud.entity.Payment;
import com.example.springcloud.lb.LoadBalancer;
import java.net.URI;
import java.util.List;
import javax.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

/**
 * (Payment)表控制层
 *
 * @author makejava
 * @since 2022-03-27 17:52:41
 */
@RestController
@RequestMapping("consumer")
@Slf4j
public class ConsumerController {

    @Resource
    private RestTemplate restTemplate;

    @Resource
    private LoadBalancer loadBalancer;

    @Resource
    private DiscoveryClient discoveryClient;

//    单机版使用固定端口，因为只有一个服务提供者
//    public static final String PAYMENT_URL = "http://localhost:8001";

    //    集群版时，服务访问地址不能写死，要让请求均衡的分摊到每一个服务提供者上
    public static final String PAYMENT_URL = "http://CLOUD-PAYMENT-SERVICE";

    /**
     * 使用GetMapping的原因 ： 用户对于商品只用查询操作，不能实现增删改（对于数据库而言）,客户端用浏览器是get请求，但是底层实质发送post调用服务端8001
     *
     * @param payment
     * @return
     */
    @GetMapping("/payment/create")
    public CommonResult<Payment> create(Payment payment) {
        log.info("payment:{}", payment);
        return restTemplate.postForObject(PAYMENT_URL + "/payment/create", payment, CommonResult.class);
    }


    @GetMapping("/payment/select/{id}")
    public CommonResult<Payment> getPayment(@PathVariable("id") Long id) {
        return restTemplate.getForObject(PAYMENT_URL + "/payment/select/" + id, CommonResult.class, id);
    }


    @GetMapping("/payment/select/entity/{id}")
    public CommonResult<Payment> getPaymentEntity(@PathVariable("id") Long id) {
        ResponseEntity<CommonResult> entity = restTemplate.getForEntity(PAYMENT_URL + "/payment/select/" + id, CommonResult.class, id);
        return entity.getStatusCode().is2xxSuccessful() ? entity.getBody() : new CommonResult<>(444, "操作失败", null);
    }


    @GetMapping("/payment/create/entity")
    public CommonResult<Payment> createEntity(Payment payment) {
        log.info("payment:{}", payment);
        ResponseEntity<CommonResult> commonResultResponseEntity = restTemplate.postForEntity(PAYMENT_URL + "/payment/create", payment, CommonResult.class);
        return commonResultResponseEntity.getStatusCode().is2xxSuccessful() ? commonResultResponseEntity.getBody() : new CommonResult<>(444, "操作失败", null);
    }


    @GetMapping("/payment/lb")
    public String getPaymentLB() {
        List<ServiceInstance> instances = discoveryClient.getInstances("CLOUD-PAYMENT-SERVICE");
        if (instances == null || instances.size() <= 0) return null;

        ServiceInstance serviceInstance = loadBalancer.instances(instances);
        URI uri = serviceInstance.getUri();
        log.info("port:{}", serviceInstance.getPort());
        return restTemplate.getForObject(uri + "/payment/lb", String.class);
    }


    // ====================> zipkin+sleuth
    @GetMapping("/payment/zipkin")
    public String paymentZipkin() {
        String result = restTemplate.getForObject("http://localhost:8001" + "/payment/zipkin/", String.class);
        return result;
    }


}

