package com.wavemaker.SpringAI.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wavemaker.SpringAI.dto.RAGRequest;
import com.wavemaker.SpringAI.service.RAGService;

@RestController
@RequestMapping("/api/rag")
public class RAGController {

   private final RAGService ragService;

    public RAGController(RAGService ragService) {
        this.ragService = ragService;
    }

    // Changed to POST and accepts the question in the request body
    @PostMapping("/pdfsearch")
    public String search(@RequestBody RAGRequest request) {
        // You can add validation here if needed
        return ragService.generateAnswer(request.getQuestion());
    }
}