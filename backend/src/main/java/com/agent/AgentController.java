package com.agent;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

// @RestController = @Controller + @ResponseBody
// Means: this class handles HTTP requests AND returns data (not HTML views)
@RestController

// @RequestMapping sets the base URL path for all methods in this class
@RequestMapping("/api")

// @CrossOrigin allows the frontend (running on a different port/origin) to call this API
// Without this, the browser blocks the request due to CORS security policy
@CrossOrigin(origins = "*")
public class AgentController {

    // Spring automatically injects AgentService here (Dependency Injection)
    private final AgentService agentService;

    // Constructor injection — Spring sees AgentService is needed and provides it
    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    // @PostMapping maps HTTP POST requests to /api/agent → this method
    // @RequestBody tells Spring: "read the JSON body and convert it to AgentRequest object"
    @PostMapping("/agent")
    public Map<String, String> chat(@RequestBody AgentRequest request) {

        // Call the agent brain with the user's message
        String reply = agentService.runAgent(request.getMessage());

        // Return a simple JSON response: { "reply": "..." }
        // Spring automatically converts this Map to JSON
        return Map.of("reply", reply);
    }
}
