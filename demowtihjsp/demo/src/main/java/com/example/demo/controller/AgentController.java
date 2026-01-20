package com.example.demo.controller;

import com.example.demo.dto.AgentRequest;
import com.example.demo.service.AgentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AgentController {

    private final AgentService agentService;

    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    // Load JSP form
    @GetMapping("/")
    public String showForm() {
        return "index";
    }

    // Run Agent from JSP
    @PostMapping("/run-agent")
    public String runAgent(@RequestParam("goal") String goal, Model model) {

        String output = agentService.callGemini(goal);

        model.addAttribute("result", output);

        return "dietResponse";
    }
}
