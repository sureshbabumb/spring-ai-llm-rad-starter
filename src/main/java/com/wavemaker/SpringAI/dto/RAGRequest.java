package com.wavemaker.SpringAI.dto;

/**
 * Data Transfer Object (DTO) for the RAG request body.
 */
public class RAGRequest {
    private String question;

    // Getters and Setters
    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    // Default constructor needed for Jackson/Spring serialization
    public RAGRequest() {}
}