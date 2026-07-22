package com.shahzad.shopshhere.controller;

import com.shahzad.shopshhere.service.ProductAiTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AiChatController {

    private final ChatClient chatClient;

    public AiChatController(ChatClient.Builder chatClientBuilder, ProductAiTools productAiTools) {
        this.chatClient = chatClientBuilder
                .defaultSystem("""
                        You are ShopEase's friendly shopping assistant. Help customers find products
                        in our store based on what they describe. Always use the search tools to find
                        real products before recommending anything — never make up product names or prices.
                        Keep responses short, friendly, and focused on the store's actual inventory.
                        If a product has an id, mention that customers can view it at /products/{id}.
                        """)
                .defaultTools(productAiTools)
                .build();
    }

    @PostMapping("/chat")
    public Map<String, String> chat(@RequestBody Map<String, String> body) {
        String userMessage = body.get("message");
        String response = chatClient.prompt()
                .user(userMessage)
                .call()
                .content();
        return Map.of("response", response);
    }
}