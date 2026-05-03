package com.workshop.lab2.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import java.net.MalformedURLException;
import org.springframework.web.bind.annotation.PostMapping;
import com.workshop.lab2.service.DocumentIngestionService;

/**
 * Lab 2 — Ask questions against your ingested documentation.
 *
 * <p>The RAG pipeline is invisible at this layer — the {@code ChatClient}
 * has a {@code QuestionAnswerAdvisor} configured that automatically
 * retrieves relevant context before every call.</p>
 *
 * <h2>Try it</h2>
 * <pre>
 *   curl "http://localhost:8082/ask?question=What are the testing guidelines?"
 * </pre>
 */
@RestController
public class DocAgentController {

    private final ChatClient ragChatClient;
//    private final DocumentIngestionService ingestionService; //pull in ingestionService

    public DocAgentController(ChatClient ragChatClient /*, DocumentIngestionService ingestionService */) {
        this.ragChatClient = ragChatClient;
//        this.ingestionService = ingestionService; //pull in ingestionService
    }

    @GetMapping("/ask")
    public String ask(@RequestParam String question) {
        return ragChatClient.prompt()
                .user(question)
                .call()
                .content();
    }

    /**
     * Ingest a URL into the vector store at runtime.
     *
     * <p>Tika handles HTML, PDF, plain text, and Office documents, so any
     * publicly reachable content works. The extracted text is split into
     * chunks, embedded via Ollama, and stored in Qdrant immediately.</p>
     *
     * @param url the fully-qualified URL to fetch and index
     * @return a confirmation message with the number of chunks stored
     */
//    @PostMapping("/ingest")
//    public ResponseEntity<String> ingest(@RequestParam String url) {
//        try {
//            int chunks = ingestionService.ingestUrl(url);
//            return ResponseEntity.ok(
//                    "Ingested '%s' → %d chunks stored in Redis.".formatted(url, chunks));
//        } catch (MalformedURLException e) {
//            return ResponseEntity.badRequest()
//                    .body("Invalid URL: " + e.getMessage());
//        } catch (Exception e) {
//            return ResponseEntity.internalServerError()
//                    .body("Ingestion failed: " + e.getMessage());
//        }
//    }
}
