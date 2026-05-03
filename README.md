# Spring AI & Agents: Building Your Local Developer Sidekick

A hands-on workshop where Java developers build AI agents that run entirely on their laptop — no cloud API keys required.

## What You'll Build

1. **Lab 1** — A Spring Boot app that chats with a local LLM via Ollama
2. **Lab 2** — A RAG-powered documentation agent backed by Redis
3. **Lab 3** — A Java MCP filesystem server built with Spring AI
4. **Lab 4** — A code review agent using Embabel's goal-oriented planning
5. **Lab 5** — A full developer sidekick that reads your project and writes code to disk (consumes the Lab 3 MCP server)

## Quick Start

```bash
# 1. Start infrastructure
# The Ollama image (dashaun/testcontainer-ollama-qwen2.5-coder_1.5b) ships with
# both qwen2.5-coder:1.5b and nomic-embed-text pre-baked — no model pull needed.
cd infra && docker compose up -d

# 2. Run Lab 1
cd ../labs/lab-1-hello-llm
./mvnw spring-boot:run

# 3. Test it
curl "http://localhost:8080/chat?message=Hello"
```

## Prerequisites

- Java 21
- Maven 3.9+
- Docker with Compose v2
- 16 GB RAM recommended (8 GB minimum)
- No internet required after initial setup

## The Stack

| Component | Technology |
|-----------|-----------|
| Framework | Spring Boot 4.0.5 |
| AI Layer | Spring AI 2.0.0-M5 |
| Agents | Embabel 0.3.5 |
| Tools | Spring AI MCP Server + MCP Client |
| LLM | Ollama + qwen2.5-coder:1.5b |
| Embeddings | nomic-embed-text |
| Vector DB | Redis Stack (RediSearch) |
