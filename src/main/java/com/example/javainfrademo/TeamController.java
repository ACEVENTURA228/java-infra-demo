package com.example.javainfrademo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class TeamController {

    @GetMapping("/team")
    public Map<String, String> team() {
        return Map.of(
                "team", "Team of 4 students",
                "course", "IT Infrastructure",
                "project", "Java Service Deployment and Dockerization"
        );
    }
}