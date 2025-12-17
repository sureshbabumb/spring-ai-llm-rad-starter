package com.wavemaker.SpringAI.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore; // Required for manual construction
import org.springframework.beans.factory.annotation.Qualifier; // Required for conflict resolution
import org.springframework.jdbc.core.JdbcTemplate; // Required for VectorStore construction
import org.springframework.stereotype.Service;

/**
 * Service responsible for executing Retrieval-Augmented Generation (RAG) queries.
 * NOTE: This implementation bypasses standard Spring AI auto-configuration by manually 
 * constructing the VectorStore and ChatClient to resolve dependency conflicts caused by 
 * having multiple model providers. This makes the service tightly coupled.
 */
@Service
public class RAGService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore; // Now stored here for potential use by other methods

    /**
     * Initializes the RAGService by manually constructing the VectorStore and ChatClient.
     */
    public RAGService(
        // Inject dependencies needed for VectorStore construction
        JdbcTemplate jdbcTemplate,
        @Qualifier("googleGenAiTextEmbedding") EmbeddingModel embeddingModel,
        
        // Inject dependencies needed for ChatClient construction
        @Qualifier("googleGenAiChatModel") ChatModel chatModel) {

        // 1. MANUALLY CONSTRUCT VectorStore (Resolves EmbeddingModel conflict)
        this.vectorStore = PgVectorStore.builder(jdbcTemplate, embeddingModel)
                .build();
        
        // --- RAG Pipeline Setup ---

        // 2. Create the Document Retriever:
        VectorStoreDocumentRetriever documentRetriever = VectorStoreDocumentRetriever.builder()
                .vectorStore(this.vectorStore) 
                .build();
        
        // 3. Create the RAG Advisor:
        RetrievalAugmentationAdvisor retrievalAugmentationAdvisor = RetrievalAugmentationAdvisor.builder()
                .documentRetriever(documentRetriever)
                .build();
        
        // 4. MANUALLY CONSTRUCT ChatClient (Resolves ChatModel conflict)
        this.chatClient = ChatClient.builder(chatModel)
                .defaultAdvisors(retrievalAugmentationAdvisor)
                .build();
    }

    /**
     * Generates an answer using the RAG pipeline.
     */
    public String generateAnswer(String question) {
        return this.chatClient.prompt()
                .system("You are a helpful and accurate assistant. Base your answers ONLY on the provided context. If the answer is not in the context, state that clearly.")
                .user(question)
                .call()
                .content();
    }

    // You must provide a way to access the VectorStore for the IngestionService to work.
    // If your IngestionService used constructor injection, you MUST update it to call this method.
    public VectorStore getVectorStore() {
        return vectorStore;
    }
}