package com.example.demo.dto;

public class AgentRequest {
    private String goal;

    public AgentRequest() {}
    public AgentRequest(String goal) { this.goal = goal; }

    public String getGoal() { return goal; }
    public void setGoal(String goal) { this.goal = goal; }
}
