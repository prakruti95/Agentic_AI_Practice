package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;

import com.example.demo.dto.AgentRequest;
import com.example.demo.dto.AgentResponse;
import com.example.demo.model.StepResult;
import com.example.demo.service.AgentService;

@RestController
@RequestMapping("/api/agent")
public class AgentController {

    private final AgentService agentService;

    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    @PostMapping("/run")
    public ResponseEntity<AgentResponse> runAgent(@RequestBody AgentRequest request) {
        String goal = request.getGoal();
        List<StepResult> steps = agentService.runAgent(goal);
        String finalMsg = "Agent completed " + steps.size() + " step-results for goal: " + goal;
        AgentResponse response = new AgentResponse(goal, steps, finalMsg);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/ping")
    public ResponseEntity<String> ping() {
        return ResponseEntity.ok("Agentic single-agent service is up");
    }
}
