package com.example.demo.service;

import com.example.demo.dto.AgentRequest;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AgentService {

    private final GeminiApi geminiApi;

    public AgentService(GeminiApi geminiApi) {
        this.geminiApi = geminiApi;
    }

    public String callGemini(String goal) {

        String requestJson = """
                {
                  "goal": "%s"
                }
                """.formatted(goal);

        // direct call Gemini internally
        return geminiApi.generateContent(goal);
    }
}
