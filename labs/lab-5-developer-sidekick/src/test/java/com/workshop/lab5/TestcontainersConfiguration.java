package com.workshop.lab4;

import org.springframework.boot.test.context.TestConfiguration;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.ollama.OllamaContainer;
import org.testcontainers.utility.DockerImageName;

/**
 * Provisions Ollama + Redis Stack containers for tests so {@code ./mvnw test}
 * works without the workshop {@code infra/} stack running.
 *
 * <p>Uses the same images the workshop ships:</p>
 * <ul>
 *   <li>{@code dashaun/testcontainer-ollama-qwen2.5-coder_1.5b:latest} — pre-baked
 *       with both {@code qwen2.5-coder:1.5b} and {@code nomic-embed-text}.</li>
 *   <li>{@code redis/redis-stack:latest} — bundles RediSearch for vector similarity.</li>
 * </ul>
 *
 * <p>Lab 5 transitively pulls Spring AI 1.1.x via Embabel. To avoid binding to a
 * Spring AI version-specific connection-details factory, container endpoints are
 * published as <em>system properties</em> in a static initializer so they win
 * against {@code application.yml} regardless of when Embabel's autoconfigure
 * resolves them.</p>
 *
 * <p>Test classes should call {@link #boot()} from their own static block to
 * ensure this class is loaded — and therefore that the containers start —
 * <strong>before</strong> Spring's autoconfigure runs.</p>
 */
@TestConfiguration(proxyBeanMethods = false)
public class TestcontainersConfiguration {

    static final DockerImageName OLLAMA_IMAGE = DockerImageName
            .parse("dashaun/testcontainer-ollama-qwen2.5-coder_1.5b:latest")
            .asCompatibleSubstituteFor("ollama/ollama");

    static final DockerImageName REDIS_IMAGE = DockerImageName.parse("redis/redis-stack:latest");

    /** Singleton Ollama container reused across tests in this module. */
    public static final OllamaContainer OLLAMA = new OllamaContainer(OLLAMA_IMAGE);

    /** Singleton Redis Stack container reused across tests in this module. */
    public static final GenericContainer<?> REDIS =
            new GenericContainer<>(REDIS_IMAGE).withExposedPorts(6379);

    static {
        OLLAMA.start();
        REDIS.start();

        String ollamaUrl = OLLAMA.getEndpoint();
        System.setProperty("spring.ai.ollama.base-url", ollamaUrl);
        System.setProperty("embabel.agent.platform.models.ollama.base-url", ollamaUrl);

        System.setProperty("spring.data.redis.host", REDIS.getHost());
        System.setProperty("spring.data.redis.port", String.valueOf(REDIS.getMappedPort(6379)));
    }

    /**
     * No-op method whose only purpose is to force class initialisation
     * (and therefore the static block above) when called from a test class's
     * own static initialiser.
     */
    public static void boot() { /* class init has already happened */ }
}
