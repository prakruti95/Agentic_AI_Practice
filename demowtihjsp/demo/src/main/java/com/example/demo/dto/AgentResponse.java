package com.example.demo.dto;

import java.util.List;

import com.example.demo.model.StepResult;

public class AgentResponse {
    private String goal;
    private List<StepResult> steps;
    private String finalMessage;

    public AgentResponse(String goal, List<StepResult> steps, String finalMessage) {
        this.goal = goal;
        this.steps = steps;
        this.finalMessage = finalMessage;
    }

    public String getGoal() {
        return goal;
    }

    public List<StepResult> getSteps() {
        return steps;
    }

    public String getFinalMessage() {
        return finalMessage;
    }
}
