package com.wavemaker.SpringAI.controller;

import org.springframework.ai.anthropic.AnthropicChatModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wavemaker.SpringAI.dto.RAGRequest;
import com.wavemaker.SpringAI.service.ProcessPromptService;

@RestController
@RequestMapping("/api/claude")
public class ClaudeController {

    private final ChatClient chatClient;

    public ClaudeController(AnthropicChatModel claudeChatModel) {
        this.chatClient = ChatClient.builder(claudeChatModel).build();
    }

    @PostMapping("/summarize")
    public String summarize(@RequestBody RAGRequest prompt) {
        return chatClient.prompt()
                         .user(ProcessPromptService.process(prompt.getQuestion()))
                         .call()
                         .content();
    }
}
