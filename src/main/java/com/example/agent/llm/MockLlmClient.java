package com.example.agent.llm;

import org.springframework.stereotype.Component;

@Component
public class MockLlmClient implements LlmClient {

    @Override
    public String generate(String prompt) {
        if (prompt.contains("analyze")) {
            return "I understand the request. I can answer directly.";
        }
        return "Here is the final answer based on reasoning.";
    }
}
