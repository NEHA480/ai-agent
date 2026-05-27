package com.agent;

// This is a simple POJO (Plain Old Java Object) — a data container
// Spring automatically maps the incoming JSON body { "message": "..." } to this class
public class AgentRequest {

    private String message; // holds the user's question/input

    // Getter — Spring needs this to read the value
    public String getMessage() {
        return message;
    }

    // Setter — Spring needs this to set the value from JSON
    public void setMessage(String message) {
        this.message = message;
    }
}
