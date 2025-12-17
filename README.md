# SpringAI

SpringAI is a small Spring Boot Java application demonstrating integration with multiple AI chat providers and a simple Retrieval-Augmented Generation (RAG) setup.

**Key features**
- Switchable AI provider selection via configuration (`ai.provider`).
- Chat endpoints for different providers (`Gemini`, `OpenAI`, `Claude`).
- RAG-enabled chat client using a `VectorStore` document retriever and `RetrievalAugmentationAdvisor`.

**Project layout**
- `pom.xml` — Maven build file.
- `src/main/java/com/wavemaker/SpringAI/config` — configuration classes (`RAGProviderConfig`, `EmbeddingProviderConfig`, `IngestionConfig`).
- `src/main/java/com/wavemaker/SpringAI/controller` — REST controllers (`OpenAIController`, `GeminiController`, `ClaudeController`, `RAGController`).
- `src/main/java/com/wavemaker/SpringAI/service` — services (`ProcessPromptService`, `RAGService`).
- `src/main/java/com/wavemaker/SpringAI/dto` — DTOs such as `RAGRequest`.
- `src/main/resources/application.properties` — runtime configuration.
- `src/main/resources/data` — project data/resources for ingestion.

**Requirements**
- Java 17+ (verify `maven-compiler-plugin` source/target in `pom.xml`).
- Maven 3.6+ (or use the included `mvnw` / `mvnw.cmd`).

**Configuration**
- Edit [src/main/resources/application.properties](src/main/resources/application.properties) to set provider and other settings.
  - `ai.provider` — set to `gemini` to use Gemini models, otherwise the app will use the OpenAI model bean.

**Build & Run**
- Build:

```bash
mvnw clean package
# or
mvn clean package
```

- Run:

```bash
java -jar target/SpringAI-0.0.1-SNAPSHOT.jar
# or during development
mvnw spring-boot:run
```

The application runs on port `8080` by default (Spring Boot default). Adjust `server.port` in `application.properties` if needed.

**Endpoints (examples)**
- `POST /openai/chat` — OpenAI chat endpoint (controller: `OpenAIController`).
- `POST /gemini/chat` — Gemini chat endpoint (controller: `GeminiController`).
- `POST /claude/chat` — Claude chat endpoint (controller: `ClaudeController`).
- `POST /rag/chat` — RAG-enabled chat endpoint (controller: `RAGController`).

Example curl (adjust path and payload to match controller signatures):

```bash
curl -X POST http://localhost:8080/rag/chat \
  -H "Content-Type: application/json" \
  -d '{"prompt":"Explain dependency injection", "topK":5}'
```

**RAG details**
- `RAGProviderConfig` wires a `ChatClient` with a `RetrievalAugmentationAdvisor` using a `VectorStoreDocumentRetriever` built from the application's `VectorStore` bean. Ensure your vector store is configured and populated via the ingestion/config flow in `IngestionConfig` / `EmbeddingProviderConfig`.


**Data ingestion**
- Put source documents under `src/main/resources/data` (or the data path configured) and run ingestion logic (see `IngestionConfig`) to populate the `VectorStore` used by RAG.

**Extending**
- Add or tune `ChatModel` beans to support additional model parameters or providers.
- Implement additional document retrievers or vector stores by providing beans implementing the `VectorStore` interface.

**Contributing**
- Fork, create a feature branch, and open a PR with changes.

**License**
- Project does not include a license file; add one if you plan to publish.


If you'd like, I can also:
- Add example request/response payloads for each controller.
- Add a small sample `.env` or `application.properties` with common settings.

