package dev.aether.orchestrator.dto;

public record ServiceStatusResponse(
        String service,
        String status,
        String version) {

}
