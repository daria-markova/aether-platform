package dev.aether.orchestrator.dto;

import java.util.UUID;

public record TaskResponse(
        UUID id,
        String task,
        TaskStatus status) {
}
