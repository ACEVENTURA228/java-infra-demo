package com.example.javainfrademo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class StatusController {

    @GetMapping("/status")
    public Map<String, String> status() {
        return Map.of(
                "status", "running",
                "service", "Java Infrastructure Demo",
                "version", "1.0"
        );
    }
}