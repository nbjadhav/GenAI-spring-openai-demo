package com.example.spring.openai.demo.client;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class ChatOptionsAndSteaming {

    private final ChatClient chatClient;

    public ChatOptionsAndSteaming(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public String chatWithLLM(String message){
        ChatOptions chatOptions = ChatOptions.builder()
                .temperature(0.3)
                .model("llama3")// if we pass invalid model - not found error
                .maxTokens(10)
                .build();
        return chatClient
                .prompt(message)
                .options(chatOptions)
                .call()
                .content();
    }

    public Flux<String> chatWithStreaming(String message){
        return chatClient
                .prompt(message)
                .stream()
                .content();
    }
}
