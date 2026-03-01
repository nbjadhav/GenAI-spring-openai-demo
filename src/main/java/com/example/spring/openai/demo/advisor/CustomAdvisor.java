package com.example.spring.openai.demo.advisor;

import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;

public class CustomAdvisor implements CallAdvisor {

    @Override
    public ChatClientResponse adviseCall(ChatClientRequest chatClientRequest, CallAdvisorChain callAdvisorChain) {

        ChatClientResponse chatClientResponse = callAdvisorChain.nextCall(chatClientRequest);
        String model = chatClientResponse.chatResponse().getMetadata().getModel();
        int promtTokens = chatClientResponse.chatResponse().getMetadata().getUsage().getPromptTokens();
        int completionTokens = chatClientResponse.chatResponse().getMetadata().getUsage().getCompletionTokens();
        int totalTokens = chatClientResponse.chatResponse().getMetadata().getUsage().getTotalTokens();

        System.out.println("Total tokens :"+ totalTokens);
        return chatClientResponse;
    }

    @Override
    public String getName() {
        return "CustomAdvisor";
    }

    @Override
    public int getOrder() {
        return 0;
    }
}
