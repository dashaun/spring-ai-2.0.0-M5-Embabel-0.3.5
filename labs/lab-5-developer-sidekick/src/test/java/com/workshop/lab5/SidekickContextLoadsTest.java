package com.workshop.lab5;

import com.workshop.lab5.tools.FileSystemTools;
import io.modelcontextprotocol.client.McpSyncClient;
import io.modelcontextprotocol.spec.McpSchema;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Boots the full Lab 5 application context with real Ollama (Spring AI) and
 * real Redis Stack (vector store) provisioned by Testcontainers — and a mocked
 * {@link McpSyncClient} so the tests do not require Lab 3 to be running.
 *
 * <p>Demonstrates that Lab 5 is fully testable in isolation: no {@code infra/}
 * stack, no Lab 3 server. {@link TestcontainersConfiguration} starts Ollama
 * and Redis Stack on demand and publishes their endpoints as system properties.</p>
 */
@SpringBootTest(properties = "spring.main.allow-bean-definition-overriding=true")
@Import({TestcontainersConfiguration.class, SidekickContextLoadsTest.MockMcpConfig.class})
class SidekickContextLoadsTest {

    // Force TestcontainersConfiguration's static init (container start +
    // system properties) before Spring Boot's autoconfigure runs.
    static { TestcontainersConfiguration.boot(); }

    @Autowired
    FileSystemTools fileSystemTools;

    @Test
    void contextLoads_andFileSystemToolsBacksOntoMockedMcpClient() {
        String result = fileSystemTools.listProjectFiles("sample-project");
        assertThat(result).contains("pom.xml");
    }

    /**
     * Replaces the real MCP client (which would try to connect to Lab 3's
     * server) with a mock. The agent's {@code FileSystemTools} delegates to
     * this client, so callers see the same Java surface — without needing
     * Lab 3 to be up.
     */
    @TestConfiguration(proxyBeanMethods = false)
    static class MockMcpConfig {

        @Bean
        @Primary
        McpSyncClient mcpSyncClient() {
            McpSyncClient mock = mock(McpSyncClient.class);
            when(mock.callTool(any(McpSchema.CallToolRequest.class)))
                    .thenAnswer(invocation -> new McpSchema.CallToolResult(
                            List.of(new McpSchema.TextContent(
                                    "pom.xml\nsrc/main/java/com/example/SampleApplication.java")),
                            false));
            return mock;
        }
    }
}
