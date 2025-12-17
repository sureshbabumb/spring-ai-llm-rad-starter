package com.wavemaker.SpringAI.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RAGProviderConfig {

    @Value("${ai.provider}")
    private String provider;

    @Bean
    public ChatClient ragChatClient(
            VectorStore vectorStore,

            @Qualifier("googleGenAiChatModel")
            ChatModel geminiChatModel,

            @Qualifier("openAiChatModel")
            ChatModel openAiChatModel
    ) {

        ChatModel selectedChatModel =
                provider.equalsIgnoreCase("gemini")
                        ? geminiChatModel
                        : openAiChatModel;

        VectorStoreDocumentRetriever retriever =
                VectorStoreDocumentRetriever.builder()
                        .vectorStore(vectorStore)
                        .build();

        RetrievalAugmentationAdvisor ragAdvisor =
                RetrievalAugmentationAdvisor.builder()
                        .documentRetriever(retriever)
                        .build();

        return ChatClient.builder(selectedChatModel)
                .defaultAdvisors(ragAdvisor)
                .build();
    }
}
