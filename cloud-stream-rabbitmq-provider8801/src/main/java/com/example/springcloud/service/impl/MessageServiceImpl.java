package com.example.springcloud.service.impl;

import com.example.springcloud.service.MessageService;
import java.util.UUID;
import javax.annotation.Resource;
import org.springframework.cloud.stream.annotation.EnableBinding;
import org.springframework.cloud.stream.messaging.Source;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.support.MessageBuilder;

/**
 * Author : Rimeco
 * Date   : 2022-04-12 15:29
 * Description:
 */
@EnableBinding(Source.class)
public class MessageServiceImpl implements MessageService {

    @Resource
    private MessageChannel output;

    @Override
    public String sendMessage() {
//        创建随机序列号
        String serial = UUID.randomUUID().toString();
//        创建并发送消息
        output.send(MessageBuilder.withPayload(serial).build());
        return serial;
    }
}
