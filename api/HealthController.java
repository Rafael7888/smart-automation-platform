package com.rafaelnobre.sap.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
public class HealthController {

    @GetMapping
    public Map<String, Object> status() {
        return Map.of(
                "status", "UP",
                "service", "smart-automation-platform",
                "timestamp", Instant.now().toString()
        );
    }

    @GetMapping("/ping")
    public Map<String, String> ping() {
        return Map.of("pong", "ok");
    }
}
