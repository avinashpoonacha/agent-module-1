package com.example.agent.core;

import java.util.ArrayList;
import java.util.List;

public class AgentState {

    private final String userInput;
    private final List<AgentStep> steps = new ArrayList<>();
    private boolean completed;
    private String finalAnswer;

    public AgentState(String userInput) {
        this.userInput = userInput;
    }

    public String userInput() { return userInput; }
    public List<AgentStep> steps() { return steps; }

    public void addStep(AgentStep step) {
        steps.add(step);
    }

    public boolean isCompleted() {
        return completed;
    }

    public void complete(String answer) {
        this.completed = true;
        this.finalAnswer = answer;
    }

    public String finalAnswer() {
        return finalAnswer;
    }
}
