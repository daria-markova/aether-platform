package dev.aether.orchestrator.controller;

import dev.aether.orchestrator.dto.ServiceStatusResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/status")
public class StatusController {
    @GetMapping
    public ServiceStatusResponse getStatus() {
        return new ServiceStatusResponse("orchestrator-service", "UP", "0.1.0");
    }

}
