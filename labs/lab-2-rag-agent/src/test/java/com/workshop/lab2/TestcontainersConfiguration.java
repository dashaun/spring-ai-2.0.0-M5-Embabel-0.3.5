package com.workshop.lab2;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.ollama.OllamaContainer;
import org.testcontainers.utility.DockerImageName;

/**
 * Provisions Ollama + Redis Stack for tests so {@code ./mvnw test} works
 * without the workshop {@code infra/} stack running.
 *
 * <p>Uses the same images the workshop ships:</p>
 * <ul>
 *   <li>{@code dashaun/testcontainer-ollama-qwen2.5-coder_1.5b:latest} — pre-baked
 *       with both {@code qwen2.5-coder:1.5b} and {@code nomic-embed-text}.</li>
 *   <li>{@code redis/redis-stack:latest} — bundles RediSearch for vector similarity.</li>
 * </ul>
 */
@TestConfiguration(proxyBeanMethods = false)
public class TestcontainersConfiguration {

    static final DockerImageName OLLAMA_IMAGE = DockerImageName
            .parse("dashaun/testcontainer-ollama-qwen2.5-coder_1.5b:latest")
            .asCompatibleSubstituteFor("ollama/ollama");

    static final DockerImageName REDIS_IMAGE = DockerImageName.parse("redis/redis-stack:latest");

    @Bean
    @ServiceConnection
    OllamaContainer ollama() {
        return new OllamaContainer(OLLAMA_IMAGE);
    }

    @Bean
    @ServiceConnection(name = "redis")
    GenericContainer<?> redis() {
        return new GenericContainer<>(REDIS_IMAGE).withExposedPorts(6379);
    }
}
