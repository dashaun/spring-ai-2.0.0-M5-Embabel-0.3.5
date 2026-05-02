package com.workshop.lab1;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Lab 1 — Your first conversation with a local LLM.
 *
 * <h2>What you'll learn</h2>
 * <ul>
 *   <li>How Spring AI's {@link ChatClient} abstracts away the LLM provider.</li>
 *   <li>How to send a prompt and receive a response — just like calling any service.</li>
 *   <li>How system prompts shape the personality of your assistant.</li>
 * </ul>
 *
 * <h2>Exercises</h2>
 * <ol>
 *   <li>Start the app and hit {@code /chat?message=Hello}. Observe the response.</li>
 *   <li>Modify the system prompt to make the assistant respond as a pirate.</li>
 *   <li>Add a new endpoint {@code /explain} that asks the LLM to explain a Java concept.</li>
 * </ol>
 */
@RestController
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultSystem("""
                    You are a helpful Java developer assistant.
                    You give concise, accurate answers with code examples when appropriate.
                    Always use modern Java idioms (records, pattern matching).
                    """)
//                .defaultSystem("""
//                    You are a helpful Java developer assistant.
//                    You give concise, accurate answers with code examples when appropriate.
//                    Always use modern Java idioms (records, pattern matching).
//                    Respond in the style of a Pirate!
//                    """)
                .build();
    }

    @GetMapping("/chat")
    public String chat(@RequestParam(defaultValue = "Hello!") String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    // =========================================================================
    // TODO (Exercise): Implement the /explain endpoint
    // =========================================================================
//    @GetMapping("/explain")
//    public String explain(@RequestParam(defaultValue = "HashMap") String concept) {
//        return chatClient.prompt()
//                .system("""
//                        You are a helpful Spring Developer Advocate.
//                        You give concise, accurate answers.
//                        Respond as if you are teaching a 100 level course on Java for new developers.
//                        """)
//                .user(u -> u.text("Explain the Java concept {concept}").param("concept", concept))
//                .call()
//                .content();
//    }
}
