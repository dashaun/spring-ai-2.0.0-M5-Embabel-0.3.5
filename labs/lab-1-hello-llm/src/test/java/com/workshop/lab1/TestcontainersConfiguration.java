package com.workshop.lab1;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.ollama.OllamaContainer;
import org.testcontainers.utility.DockerImageName;

/**
 * Provisions an Ollama container for tests so {@code ./mvnw test} works
 * without the workshop {@code infra/} stack running.
 *
 * <p>Uses the same pre-baked image the workshop ships ({@code qwen2.5-coder:1.5b}
 * already pulled), so the first test run does not have to download a model.</p>
 */
@TestConfiguration(proxyBeanMethods = false)
public class TestcontainersConfiguration {

    static final DockerImageName OLLAMA_IMAGE = DockerImageName
            .parse("dashaun/testcontainer-ollama-qwen2.5-coder_1.5b:latest")
            .asCompatibleSubstituteFor("ollama/ollama");

    @Bean
    @ServiceConnection
    OllamaContainer ollama() {
        return new OllamaContainer(OLLAMA_IMAGE);
    }
}
