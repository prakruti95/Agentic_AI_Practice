package com.example.demo.model;

public class StepResult {
    private String step;
    private String output;

    public StepResult(String step, String output) {
        this.step = step;
        this.output = output;
    }

    public String getStep() {
        return step;
    }

    public String getOutput() {
        return output;
    }
}
