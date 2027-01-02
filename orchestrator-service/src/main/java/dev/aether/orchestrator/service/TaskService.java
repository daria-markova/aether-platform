package dev.aether.orchestrator.service;

import dev.aether.orchestrator.dto.CreateTaskRequest;
import dev.aether.orchestrator.dto.TaskResponse;
import dev.aether.orchestrator.dto.TaskStatus;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class TaskService {
    public TaskResponse createTask(CreateTaskRequest request) {
        return new TaskResponse(
                UUID.randomUUID(),
                request.task(),
                TaskStatus.PENDING
        );
    }
}
