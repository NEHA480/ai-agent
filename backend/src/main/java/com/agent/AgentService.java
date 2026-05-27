package com.agent;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

// @Service marks this class as a Spring-managed service bean
// Spring creates one instance of this and injects it wherever needed
@Service
public class AgentService {

    // @Value reads the key from application.properties at startup
    @Value("${openai.api.key}")
    private String apiKey;

    // WebClient is Spring's modern HTTP client to call external APIs
    private final WebClient webClient = WebClient.create("https://api.openai.com");

    // This is the AGENT BRAIN — the think → act → respond loop
    public String runAgent(String userMessage) {

        // STEP 1: THINK — Build the prompt with a system role + user message
        // The system message defines the agent's behavior/personality
        // The user message is what the user typed
        Map<String, Object> requestBody = Map.of(
            "model", "gpt-4o-mini",   // which AI model to use
            "messages", List.of(
                Map.of("role", "system", "content",
                    "You are a helpful AI agent. When asked a question, " +
                    "think step by step and give a clear answer."),
                Map.of("role", "user", "content", userMessage)  // user's input
            )
        );

        // STEP 2: ACT — Send the request to OpenAI API
        // .post()         → HTTP POST request
        // .uri(...)       → endpoint URL
        // .header(...)    → Authorization header with Bearer token
        // .bodyValue(...) → attach the JSON body
        // .retrieve()     → execute the request
        // .bodyToMono()   → convert response to a reactive Mono (async wrapper)
        // .block()        → wait for the response (makes it synchronous)
        try {
            Map response = webClient.post()
                .uri("/v1/chat/completions")
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(Map.class)
                .block();

            if (response == null || !response.containsKey("choices")) {
                return "Error: No response from OpenAI. Check your API key.";
            }
            List<Map> choices = (List<Map>) response.get("choices");
            Map message = (Map) choices.get(0).get("message");
            return (String) message.get("content");
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
