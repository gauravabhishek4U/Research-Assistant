package com.research.assistant;

import org.springframework.stereotype.Service;

@Service
public class ResearchService {
    public String processContent(ResearchRequest researchRequest) {
        // Build the prompt
        String prompt = buildPrompt(researchRequest);
        // Query the AI Model API
        // Parse the response
        // Return the response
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
