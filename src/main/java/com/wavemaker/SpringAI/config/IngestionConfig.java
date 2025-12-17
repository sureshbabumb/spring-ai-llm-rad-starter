package com.wavemaker.SpringAI.config;

import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;

@Configuration
public class IngestionConfig {

    private final ResourceLoader resourceLoader;

    public IngestionConfig(ResourceLoader resourceLoader) {
        this.resourceLoader = resourceLoader;
    }

    @Bean
    public VectorStore vectorStoreInitializer(VectorStore vectorStore) {
        // 1. Read the documents
        Resource pdfResource = resourceLoader.getResource("classpath:/data/my-company-docs.pdf");
        PagePdfDocumentReader pdfReader = new PagePdfDocumentReader(pdfResource);
        List<Document> documents = pdfReader.get();

        // 2. Split the documents into smaller chunks
        TokenTextSplitter textSplitter = new TokenTextSplitter();
        List<Document> chunks = textSplitter.split(documents);

        // 3. Store the chunks (VectorStore automatically calls the EmbeddingModel)
        vectorStore.add(chunks);
        System.out.println("Ingestion Complete: " + chunks.size() + " documents embedded and stored.");
        
        return vectorStore;
    }

}