package com.wavemaker.SpringAI.config;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmbeddingProviderConfig {

    @Value("${ai.provider}")
    private String provider;

    @Bean
    public EmbeddingModel embeddingModel(
            @Qualifier("googleGenAiTextEmbedding") EmbeddingModel geminiEmbedding,
            @Qualifier("openAiEmbeddingModel") EmbeddingModel openAiEmbedding
    ) {
        return provider.equalsIgnoreCase("gemini")
                ? geminiEmbedding
                : openAiEmbedding;
    }
}
