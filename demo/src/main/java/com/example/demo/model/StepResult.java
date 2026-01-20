package com.example.demo.model;

public class StepResult {
    private String stepName;
    private String result;

    public StepResult() {}
    public StepResult(String stepName, String result) {
        this.stepName = stepName;
        this.result = result;
    }

    public String getStepName() { return stepName; }
    public void setStepName(String stepName) { this.stepName = stepName; }

    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }
}
