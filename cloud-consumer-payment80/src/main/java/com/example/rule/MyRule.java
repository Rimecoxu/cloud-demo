package com.example.rule;

import com.netflix.loadbalancer.IRule;
import com.netflix.loadbalancer.RandomRule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Author : Rimeco
 * Date   : 2022-04-02 12:20
 * Description:
 * 创建新的package的原因：官方文档明确给出了警告：这个自定义配置类不能放在@ComponentScan所扫描的当前包下以及子包下，
 * 否则我们自定义的这个配置类就会被所有的Ribbon客户端所共享，达不到特殊化定制的目的了
 */
@Configuration
public class MyRule {

    @Bean
    public IRule getRule() {
//        将负载策略定义为随机
        return new RandomRule();
    }


}
