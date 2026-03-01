package com.example.spring.openai.demo.client;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class OpenAIChatClient {

   private final ChatClient chatClient;

   public OpenAIChatClient (ChatClient.Builder builder){

       this.chatClient = builder.build();
    }

    public String chatWithLLM(String message){

        return this.chatClient.prompt(message)
                .call()
                .content();
    }

    public String chatWithOllamaLLM(String message){
        return this.chatClient.prompt(message)
                .call()
                .content();
    }
}
