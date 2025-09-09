package com.research.assistant;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class ResearchService {

    @Value("$(gemini.api.url)")
    private String geminiApiUrl;

    @Value("$(gemini.api.key)")
    private String geminiApiKey;

    private final WebClient webClient;

    public ResearchService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    public String processContent(ResearchRequest researchRequest) {
        // Build the prompt
        String prompt = buildPrompt(researchRequest);

        // Query the AI Model API
        Map<String, Object> requestBody = Map.of("contents", new Object[]{
                Map.of("parts", new Object[]{
                        Map.of("text", prompt)
                })
        });

        String response = WebClient.post()
                .uri(geminiApiUrl + geminiApiKey)
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        // Parse the response

        // Return the response
        return extractTextFromResponse(response);
    }

    private String extractTextFromResponse(String response) {
        try {

        } catch (Exception e) {
            return "Error parsing : " +e.getMessage();
        }
    }

    private String buildPrompt(ResearchRequest researchRequest){
        StringBuilder prompt = new StringBuilder();
        switch (researchRequest.getOperation()){

            case "summarize":
                prompt.append("Provide a clear and concise summary of the following text in a few sentences:\n\n");
                break;

            case "suggest":
                prompt.append("Based on the following content: suggest related topics for further reading. Format the response with clear headings and bullet points:\n\n");
                break;

            default:
                throw new IllegalArgumentException("Unknown Operation: " + researchRequest.getOperation());

        }
        prompt.append(researchRequest.getContent());
        return prompt.toString();

    }
}
