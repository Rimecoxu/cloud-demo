package com.example.springcloud.controller;

import com.example.springcloud.service.MessageService;
import javax.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Author : Rimeco
 * Date   : 2022-04-12 15:33
 * Description:
 */
@RestController
public class MessageController {

    @Resource
    private MessageService messageService;

    @GetMapping("/message/output")
    public String sendMessage() {
        String message = messageService.sendMessage();
        return message;
    }

}
