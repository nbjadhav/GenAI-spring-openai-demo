package com.example.spring.openai.demo.controller;

import com.example.spring.openai.demo.client.MessageRolesChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/openai/api")
public class MessageRolesController {

    private final MessageRolesChatClient chatClient;

    MessageRolesController(MessageRolesChatClient chatClient){
        this.chatClient = chatClient;
    }

    @PostMapping("/message")
    public String getMessageWithRoles(@RequestBody String userMessage){
        return this.chatClient.chatWithMessageRoles(userMessage);
    }

}
