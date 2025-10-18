package com.example.springcloud.controller;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.stream.annotation.EnableBinding;
import org.springframework.cloud.stream.annotation.StreamListener;
import org.springframework.cloud.stream.messaging.Sink;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

/**
 * Author : Rimeco
 * Date   : 2022-04-12 15:55
 * Description:
 */
@EnableBinding(Sink.class)
@Slf4j
@Component
public class ReceiveMessageListener {

    @Value("${server.port}")
    private String serverPort;

    @StreamListener(Sink.INPUT)
    public void receiveMessage(Message<String> message) {
//        获取消息
        String messagePayload = message.getPayload();
        log.info("message:{},serverPort:{}", messagePayload, serverPort);
    }

}
