package com.example.spring.openai.demo.controller;

import com.example.spring.openai.demo.client.ChatOptionsAndSteaming;
import com.example.spring.openai.demo.client.InMemoryChat;
import com.example.spring.openai.demo.client.OpenAIChatClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("openai/api")
public class Controller {

    private final OpenAIChatClient openAIChatClient;

    private final ChatOptionsAndSteaming chatOptionsAndSteaming;

    private final InMemoryChat inMemoryChat;

    public Controller(OpenAIChatClient openAIChatClient, ChatOptionsAndSteaming chatOptionsAndSteaming, InMemoryChat inMemoryChat){
        this.openAIChatClient = openAIChatClient;
        this.chatOptionsAndSteaming = chatOptionsAndSteaming;
        this.inMemoryChat = inMemoryChat;
    }

    @PostMapping("/chat")
    public String chat(@RequestBody String message){

        return this.openAIChatClient.chatWithOllamaLLM(message);
    }

    @GetMapping("/chat/options")
    public String chatWithOptions(@RequestParam String message){
        return this.chatOptionsAndSteaming.chatWithLLM(message);
    }

    //  MediaType = TEXT_EVENT_STREAM_VALUE - produces in key : value pair as live stream
    @GetMapping(value = "/chat/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> chatWithStream(@RequestParam String message){
        return this.chatOptionsAndSteaming.chatWithStreaming(message);
    }

    @GetMapping("/chat/inmemory")
    public String chatInMemory(@RequestParam String message, @RequestParam String userId){
        return this.inMemoryChat.chatWithInMemory(message, userId);
    }

}
