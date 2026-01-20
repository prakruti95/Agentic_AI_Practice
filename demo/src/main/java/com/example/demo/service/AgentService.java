package com.example.demo.service;

import org.springframework.stereotype.Service;
import com.example.demo.model.StepResult;
import java.util.ArrayList;
import java.util.List;

@Service
public class AgentService {

    private final GeminiApi geminiApi;

    public AgentService(GeminiApi geminiApi) {
        this.geminiApi = geminiApi;
    }

    public List<StepResult> runAgent(String goal) {
        List<StepResult> steps = new ArrayList<>();

        // Step 1: AI_REASONING
        String reasoningResult = geminiApi.generateContent(goal);
        steps.add(new StepResult("AI_REASONING", reasoningResult));

        // Step 2: SUMMARY
        String summaryResult = geminiApi.generateContent("Summarize the above for goal: " + goal);
        steps.add(new StepResult("SUMMARY", summaryResult));

        return steps;
    }
}
