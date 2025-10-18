package com.example.springcloud.lb;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.stereotype.Component;

/**
 * Author : Rimeco
 * Date   : 2022-04-02 15:10
 * Description:
 */
@Component
public class MyLB implements LoadBalancer {

    private AtomicInteger nextServerCyclicCounter = new AtomicInteger(0);

    /**
     * 获取当前调用轮数
     *
     * @return
     */
    public final int incrementAndGetModulo() {
        int current, next;
        do {
            current = nextServerCyclicCounter.get();
            System.out.println("nextServerCyclicCounter : " + current);
            next = current >= Integer.MAX_VALUE ? 0 : current + 1;
        } while (!nextServerCyclicCounter.compareAndSet(current, next));
        System.out.println("****调用轮数 : " + next);
        return next;
    }


    /**
     * 获取当前调用服务器下标，并通过该下标返回服务实例链表中的指定服务
     *
     * @param serviceInstanceList
     * @return
     */
    @Override
    public ServiceInstance instances(List<ServiceInstance> serviceInstanceList) {
        int index = incrementAndGetModulo() % serviceInstanceList.size();
        return serviceInstanceList.get(index);
    }


}
