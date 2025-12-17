📌 Overview

This project is a Spring Boot–based starter application that provides a unified and extensible abstraction layer for integrating multiple Large Language Model (LLM) providers, including OpenAI, Google Gemini, and Anthropic (Claude).
It simplifies LLM adoption in enterprise and platform applications by offering a consistent API, provider-agnostic configuration, and seamless switching between models.

In addition to LLM connectivity, the project includes native support for Vector databases and enables Retrieval-Augmented Generation (RAG) workflows using Gemini, allowing applications to generate context-aware responses grounded in external knowledge sources such as documents, APIs, or platform metadata.

🎯 Key Goals

Provide a single integration point for multiple LLM providers

Reduce vendor lock-in by allowing easy provider switching

Enable RAG-based use cases with minimal configuration

Serve as a starter / reference implementation for Spring AI–based applications

Support low-code / RAD platforms and backend services alike

🚀 Core Features
🔹 Unified LLM Integration

Abstracts provider-specific APIs behind a common interface

Supports:

OpenAI (GPT models)

Google Gemini

Anthropic (Claude)

Centralized configuration using Spring Boot properties

Extensible design to add new LLM providers easily

🔹 Vector Database Support

Built-in support for storing and querying embeddings

Designed to work with popular Vector databases (pluggable architecture)

Enables semantic search and contextual retrieval

🔹 Retrieval-Augmented Generation (RAG)

Combines LLMs with external knowledge sources

Workflow includes:

Document ingestion

Embedding generation

Vector storage

Context retrieval

Response generation using Gemini

Ensures responses are grounded, accurate, and context-aware

🔹 Spring Boot & Spring AI Friendly

Built on Spring Boot with production-ready defaults

Designed to integrate seamlessly with Spring AI

Works as:

A standalone service

A reusable starter library

A backend connector for platforms like low-code / RAD tools

🧩 Use Cases

AI-powered chatbots and assistants

Document summarization and Q&A

Knowledge-base search and exploration

Platform-level AI connectors (e.g., low-code / RAD platforms)

Enterprise applications requiring secure, configurable LLM access

🔧 Extensibility

Add new LLM providers by implementing a common interface

Swap Vector databases without changing business logic

Customize prompt templates and retrieval strategies

Plug into existing Spring Security, Observability, and Monitoring setups

🏗️ Target Audience

Java & Spring Boot developers

Teams adopting Spring AI

Platform engineers building reusable AI connectors

Enterprises experimenting with RAG architectures

Low-code / RAD platform integrators

🧭 Roadmap

Support for additional Vector databases

Multi-LLM RAG strategies

Streaming responses

Tool/function calling

Observability and cost tracking