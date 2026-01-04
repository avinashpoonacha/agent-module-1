# Module 1 – REST-Based AI Agent (Java 21 + Spring Boot)

## Overview

**agent-module-1** is a foundational learning module that demonstrates the core concepts of an AI agent implemented in Java using Spring Boot. The module showcases how an agent processes user input, performs reasoning through a series of steps, and generates a final answer using an LLM (Language Model) backend.

## Purpose

This module serves as a learning tool to understand:
- **Agent Architecture**: How an AI agent is structured with clear separation of concerns
- **Reasoning Loop**: The iterative process of thought, decision-making, and task completion
- **State Management**: Tracking agent state throughout its execution lifecycle
- **REST API Integration**: Exposing agent functionality through HTTP endpoints
- **Dependency Injection**: Using Spring framework for loose coupling and testability

## Component Flow

### 1. **Request Entry Point**
```
User → HTTP POST /agent/run → AgentController
```
- Client sends a JSON request with user input
- AgentController receives and validates the AgentRequest

### 2. **Service Layer Processing**
```
AgentController → AgentService.run(input) → Agent Interface
```
- AgentService implements the Agent interface
- Takes user input and initiates the agent execution

### 3. **Agent Execution Loop**
```
AgentState (initialized with user input)
    ↓
[while NOT completed]
    ├─ Generate Thought: LlmClient.generate("analyze: " + input)
    ├─ Record Step: Add AgentStep(thought, decision) to state
    ├─ Make Decision: Evaluate if task is complete (currently: FINISH)
    └─ If FINISH: Generate final answer and mark state as completed
    ↓
Return Completed AgentState
```

### 4. **Response Generation**
```
AgentState → Extract finalAnswer and steps → AgentResponse → Client
```
- Final answer and thought process are sent back to the client
- Client receives both the result and the reasoning steps

## Data Flow Diagram

```
┌─────────────────────────────────────────────────────────────────┐
│                          Client Request                         │
│                   POST /agent/run with input                    │
└──────────────────────────┬──────────────────────────────────────┘
                           │
                           ▼
                  ┌────────────────────┐
                  │ AgentController    │
                  │ run(AgentRequest)  │
                  └────────┬───────────┘
                           │
                           ▼
                  ┌────────────────────┐
                  │ AgentService       │
                  │ run(String input)  │
                  └────────┬───────────┘
                           │
                           ▼
                  ┌────────────────────────────────────────┐
                  │     Initialize AgentState              │
                  │  • userInput: provided input           │
                  │  • steps: empty list                   │
                  │  • completed: false                    │
                  └────────┬───────────────────────────────┘
                           │
                           ▼
              ┌────────────────────────────────┐
              │  EXECUTION LOOP                │
              │  while (!state.isCompleted())  │
              │                                │
              │  1. Generate Thought via LLM   │
              │  2. Create AgentStep           │
              │  3. Add Step to State          │
              │  4. Make Decision (FINISH)     │
              │  5. If Complete:               │
              │     - Generate Final Answer    │
              │     - Mark State Complete      │
              └────────┬───────────────────────┘
                       │
                       ▼
            ┌──────────────────────────────┐
            │  AgentState (Completed)      │
            │  • finalAnswer: string       │
            │  • steps: list of thoughts   │
            └────────┬─────────────────────┘
                     │
                     ▼
            ┌──────────────────────────────┐
            │ AgentResponse                │
            │ • answer: final answer       │
            │ • steps: list of thoughts    │
            └────────┬─────────────────────┘
                     │
                     ▼
         ┌───────────────────────────────┐
         │    Client Receives JSON       │
         │  Response with Answer & Steps │
         └───────────────────────────────┘
```

## Architecture Components

### **API Layer** (`com.example.agent.api`)
- **AgentController**: REST endpoint handler
- **AgentRequest**: DTO for incoming request with `input` field
- **AgentResponse**: DTO for outgoing response with `answer` and `steps` fields

### **Service Layer** (`com.example.agent.service`)
- **AgentService**: Orchestrates the agent execution, implements Agent interface

### **Core Logic** (`com.example.agent.core`)
- **Agent**: Interface defining the agent contract with `run(String input)` method
- **AgentState**: Maintains agent state including:
  - User input
  - List of execution steps
  - Completion status
  - Final answer
- **AgentStep**: Represents a single reasoning step with thought and decision
- **AgentDecision**: Enum for agent decisions (currently: FINISH)

### **LLM Integration** (`com.example.agent.llm`)
- **LlmClient**: Interface for language model integration with `generate(String prompt)` method
- **MockLlmClient**: Test implementation returning mock responses

## How to Run

### Prerequisites
- Java 21 or higher
- Maven 3.6.0 or higher

### Execution
```bash
mvn clean install
mvn spring-boot:run
```

The server will start on `http://localhost:8080`

## Example Request & Response

### Request
```bash
curl -X POST http://localhost:8080/agent/run \
  -H "Content-Type: application/json" \
  -d '{"input": "Explain what an AI agent is"}'
```

### Request Body
```json
{
  "input": "Explain what an AI agent is"
}
```

### Response Body
```json
{
  "answer": "An AI agent is an autonomous system...",
  "steps": [
    "Analyzing the query about AI agents...",
    "Reasoning through key concepts..."
  ]
}
```

## Key Concepts Illustrated

| Concept | Component | Purpose |
|---------|-----------|---------|
| **Agent Pattern** | Agent interface + AgentService | Core abstraction for autonomous reasoning |
| **State Management** | AgentState | Tracks execution context and progress |
| **Reasoning Steps** | AgentStep + iteration loop | Demonstrates multi-step problem solving |
| **LLM Integration** | LlmClient abstraction | Pluggable language model backend |
| **REST API** | AgentController | HTTP interface for agent access |
| **Dependency Injection** | Spring @Service, constructor injection | Loose coupling and testability |

## Extension Points

This module can be extended by:
1. **Implementing decision logic**: Enhance AgentDecision to support multiple actions (THINK, ACT, FINISH)
2. **Adding real LLM**: Replace MockLlmClient with actual LLM API integration (OpenAI, Anthropic, etc.)
3. **Tool integration**: Add agent tools/actions for web search, calculations, etc.
4. **Memory management**: Implement conversation history and context windows
5. **Concurrency**: Add async/await patterns for better performance
