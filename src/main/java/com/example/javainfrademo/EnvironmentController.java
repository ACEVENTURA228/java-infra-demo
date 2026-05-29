package com.example.javainfrademo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class EnvironmentController {

    @GetMapping("/environment")
    public Map<String, String> environment() {
        String env = System.getenv().getOrDefault("APP_ENV", "local");

        return Map.of(
                "environment", env,
                "message", "Application environment information"
        );
    }
}
