package com.agent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan
// It tells Spring Boot: "scan this package, auto-configure everything, start the app"
@SpringBootApplication
public class AgentApplication {

    public static void main(String[] args) {
        // This line boots up the embedded Tomcat server and starts the Spring context
        SpringApplication.run(AgentApplication.class, args);
    }
}
