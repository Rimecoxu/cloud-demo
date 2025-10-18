package com.example.springcloud.service;

import cn.hutool.core.util.IdUtil;
import com.netflix.hystrix.contrib.javanica.annotation.HystrixCommand;
import com.netflix.hystrix.contrib.javanica.annotation.HystrixProperty;
import java.util.concurrent.TimeUnit;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Author : Rimeco
 * Date   : 2022-04-04 18:29
 * Description:
 */
@Service
public class PaymentService {

    /**
     * 正常访问服务
     *
     * @param id
     * @return
     */
    public String paymentInfo_OK(Integer id) {
        return "当前线程名称: " + Thread.currentThread().getName() + "\t当前服务: [paymentInfo_OK] id: " + id;
    }


    /**
     * 延时访问服务，模拟处理复杂内容情况,演示降级
     * fallbackMethod : 降级处理方法
     * commandProperties:方法属性
     * execution.isolation.thread.timeoutInMilliseconds ：执行隔离线程时间设定   ：3s
     *
     * @param id
     * @return
     */
    @HystrixCommand(fallbackMethod = "paymentInfo_TimeOut_FallBackHandler", commandProperties = {
//            该请求响应时间超过 3s 则会调用降级处理方法。
            @HystrixProperty(name = "execution.isolation.thread.timeoutInMilliseconds", value = "3000")
    })
    public String paymentInfo_TimeOut(Integer id) {

//        1.模拟超时异常
        int sleepTime = 5;
        try {
            TimeUnit.SECONDS.sleep(sleepTime);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
//        2.模拟编译异常
//        int a = 10 / 0;

        return "当前线程名称: " + Thread.currentThread().getName() + "\t当前服务: [paymentInfo_TimeOut] id: " + id + "\t耗时: " + sleepTime;
    }

    /**
     * 降级处理方法fallback
     *
     * @param id
     * @return
     */
    public String paymentInfo_TimeOut_FallBackHandler(Integer id) {
        return "调用支付接口超时或异常!!!" + "\t当前线程名称: " + Thread.currentThread().getName();
    }


    //    服务熔断
    @HystrixCommand(fallbackMethod = "paymentCircuitBreaker_FallBackHandler", commandProperties = {
            @HystrixProperty(name = "circuitBreaker.enabled", value = "true"),       // 是否开启熔断器
            @HystrixProperty(name = "circuitBreaker.requestVolumeThreshold", value = "10"),  // 请求卷阈值(请求总数)
            @HystrixProperty(name = "circuitBreaker.sleepWindowInMilliseconds", value = "10000"),    // 睡眠窗口期(毫秒) : 断路器的快照时间窗，也叫做窗口期。可以理解为一个触发断路器的周期时间值，默认为10秒
            @HystrixProperty(name = "circuitBreaker.errorThresholdPercentage", value = "60"),        // 错误阈值百分比

            // 举例 : 在10秒内，发生20次以上的请求时，假如错误率达到50%以上，则断路器将被打开。（当一个窗口期过去的时候，断路器将变成半开（HALF-OPEN）状态，如果这时候发送正常的请求，Hystrix会判断当不满足错误阈值百分比时,请求会慢慢恢复，熔断器会close）
    })
    public String paymentCircuitBreaker(@PathVariable("id") Integer id) {
        if (id < 0) {
            throw new RuntimeException("******id不能为负数");
        }

        return Thread.currentThread().getName() + "\t调用成功,流水号: " + IdUtil.simpleUUID();
    }

    public String paymentCircuitBreaker_FallBackHandler(@PathVariable("id") Integer id) {
        return "id 不能为负数，请重新输入或稍后再试..." + id;
    }


}
