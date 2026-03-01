package com.example.spring.openai.demo.client;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class InMemoryChat {

    private final ChatClient chatClient;

    public InMemoryChat(ChatClient chatClient){
        this.chatClient = chatClient;
    }

    public String chatWithInMemory(String message, String userId){
        return chatClient
                .prompt(message)
                .advisors(advisorSpec -> advisorSpec.param(CONVERSATION_ID, userId))
                .call()
                .content();
    }

}
