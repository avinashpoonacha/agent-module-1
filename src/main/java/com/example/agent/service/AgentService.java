package com.example.agent.service;

import com.example.agent.core.*;
import com.example.agent.llm.LlmClient;
import org.springframework.stereotype.Service;

@Service
public class AgentService implements Agent {

    private final LlmClient llmClient;

    public AgentService(LlmClient llmClient) {
        this.llmClient = llmClient;
    }

    @Override
    public AgentState run(String input) {
        AgentState state = new AgentState(input);

        while (!state.isCompleted()) {
            String thought = llmClient.generate("analyze: " + state.userInput());
            AgentDecision decision = AgentDecision.FINISH;
            state.addStep(new AgentStep(thought, decision));

            if (decision == AgentDecision.FINISH) {
                state.complete(llmClient.generate("final answer"));
            }
        }
        return state;
    }
}
