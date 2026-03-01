package com.example.spring.openai.demo.client;

import com.example.spring.openai.demo.advisor.CustomAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageRolesChatClient {

    private final ChatClient chatClient;

    public MessageRolesChatClient(ChatClient.Builder chatClientBuiler){

        this.chatClient = chatClientBuiler.build();
    }

    public String chatWithMessageRoles(String userMessage){
        SystemMessage systemMessage = new SystemMessage("""
                Your are working as HR assistant in the corporate. So please dont answer other queries that HR related
                """);
        Prompt prompt = new Prompt(systemMessage); // passing SystemMessage in prompt
        return chatClient.prompt(prompt)
                .user(userMessage)
                .call()
                .content();
    }

    public String chatWithMessageRoles1(String userMessage){
        return chatClient.prompt()
                .advisors(List.of(new SimpleLoggerAdvisor(),new CustomAdvisor()))
                .advisors(List.of(new SafeGuardAdvisor(List.of("password, otp, addhar card"),
                        "fallback message to user",1)))
                .user(userMessage)
                .system("""
                Your are working as HR assistant in the corporate. So please dont answer other queries that HR related
                """) // here we are going with system() to pass SystemMessage to LLm
                .call()

                .content();
    }
}
