package com.tanveer.eskimiassessment.controller;

import com.tanveer.eskimiassessment.dto.HealthResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @GetMapping("/health")
    public HealthResponse health() {
        return new HealthResponse("OK");
    }
}
