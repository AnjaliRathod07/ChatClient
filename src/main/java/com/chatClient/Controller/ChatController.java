package com.chatClient.Controller;

import com.chatClient.tool.OrderTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder builder, OrderTools orderTools) {
        this.chatClient = builder
                .defaultSystem("You are the ShopSphere e-commerce assistant. Always use your available tools to look up order status and store data.")
                .defaultTools(orderTools)
                .build();
    }

    // Use this for Tool Calling (reliable)
    @GetMapping("/api/chat")
    public String chat(@RequestParam String message) {
        System.out.println(">>> Received: " + message);
        System.out.println(">>>Virtual Thread"+ Thread.currentThread() );
        return chatClient.prompt(message)
                .call()
                .content();
    }

    // Keep this for normal streaming chat
    @GetMapping(value = "/api/chat/stream", produces = MediaType.TEXT_PLAIN_VALUE)
    public Flux<String> chatStream(@RequestParam String message) {
        return chatClient.prompt(message)
                .stream()
                .content();
    }
}