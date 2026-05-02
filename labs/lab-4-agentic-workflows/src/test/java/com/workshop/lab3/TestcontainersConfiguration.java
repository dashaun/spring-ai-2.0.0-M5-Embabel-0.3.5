package com.workshop.lab3;

import org.springframework.boot.test.context.TestConfiguration;
import org.testcontainers.ollama.OllamaContainer;
import org.testcontainers.utility.DockerImageName;

/**
 * Provisions an Ollama container for tests so {@code ./mvnw test} works
 * without the workshop {@code infra/} stack running.
 *
 * <p>Uses the same pre-baked image the workshop ships ({@code qwen2.5-coder:1.5b}
 * already pulled), so the first test run does not have to download a model.</p>
 *
 * <p>Embabel transitively uses Spring AI 1.1.x and reads Ollama's URL from
 * {@code embabel.agent.platform.models.ollama.base-url} (falling back to
 * {@code spring.ai.ollama.base-url}). This config publishes both as
 * <em>system properties</em> in a static initializer so they win against
 * {@code application.yml} regardless of when Embabel resolves them.</p>
 */
@TestConfiguration(proxyBeanMethods = false)
public class TestcontainersConfiguration {

    static final DockerImageName OLLAMA_IMAGE = DockerImageName
            .parse("dashaun/testcontainer-ollama-qwen2.5-coder_1.5b:latest")
            .asCompatibleSubstituteFor("ollama/ollama");

    /** Singleton container reused across tests in this module. */
    public static final OllamaContainer OLLAMA = new OllamaContainer(OLLAMA_IMAGE);

    static {
        OLLAMA.start();
        String endpoint = OLLAMA.getEndpoint();
        System.setProperty("spring.ai.ollama.base-url", endpoint);
        System.setProperty("embabel.agent.platform.models.ollama.base-url", endpoint);
    }

    /**
     * No-op method whose only purpose is to force class initialisation
     * (and therefore the static block above) when called from a test class's
     * own static initialiser. This guarantees the container is started and
     * system properties are set before Spring's autoconfigure runs.
     */
    public static void boot() { /* class init has already happened */ }
}
