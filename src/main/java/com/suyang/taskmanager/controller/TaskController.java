package com.suyang.taskmanager.controller;

import com.suyang.taskmanager.dto.TaskRequest;
import com.suyang.taskmanager.dto.TaskResponse;
import com.suyang.taskmanager.entity.Task;
import com.suyang.taskmanager.entity.User;
import com.suyang.taskmanager.service.TaskService;
import com.suyang.taskmanager.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@Tag(
        name = "Task Management",
        description = "Create, view, update and delete tasks for the authenticated user"
)
public class TaskController {

    private final TaskService taskService;
    private final UserService userService;

    public TaskController(
            TaskService taskService,
            UserService userService
    ) {
        this.taskService = taskService;
        this.userService = userService;
    }

    @Operation(
            summary = "Get all tasks",
            description = "Returns all tasks belonging to the authenticated user"
    )
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getTasks(
            Authentication authentication
    ) {

        User user = getCurrentUser(authentication);

        List<TaskResponse> responses = taskService
                .getTasksByUser(user)
                .stream()
                .map(this::toResponse)
                .toList();

        return ResponseEntity.ok(responses);
    }

    @Operation(
            summary = "Get task by ID",
            description = "Returns a specific task if it belongs to the authenticated user"
    )
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTaskById(
            @PathVariable Long id,
            Authentication authentication
    ) {

        User user = getCurrentUser(authentication);

        Task task = taskService
                .getTaskByIdAndUser(id, user)
                .orElseThrow(() ->
                        new RuntimeException("Task not found")
                );

        return ResponseEntity.ok(toResponse(task));
    }

    @Operation(
            summary = "Create task",
            description = "Creates a new task for the authenticated user"
    )
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            Authentication authentication,
            @Valid @RequestBody TaskRequest request
    ) {

        User user = getCurrentUser(authentication);

        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(request.getStatus())
                .user(user)
                .build();

        Task savedTask = taskService.createTask(task);

        return ResponseEntity.ok(toResponse(savedTask));
    }

    @Operation(
            summary = "Update task",
            description = "Updates an existing task if it belongs to the authenticated user"
    )
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(
            @PathVariable Long id,
            Authentication authentication,
            @Valid @RequestBody TaskRequest request
    ) {

        User user = getCurrentUser(authentication);

        Task task = taskService
                .getTaskByIdAndUser(id, user)
                .orElseThrow(() ->
                        new RuntimeException("Task not found")
                );

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());

        Task updatedTask = taskService.updateTask(task);

        return ResponseEntity.ok(toResponse(updatedTask));
    }

    @Operation(
            summary = "Delete task",
            description = "Deletes a task if it belongs to the authenticated user"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable Long id,
            Authentication authentication
    ) {

        User user = getCurrentUser(authentication);

        Task task = taskService
                .getTaskByIdAndUser(id, user)
                .orElseThrow(() ->
                        new RuntimeException("Task not found")
                );

        taskService.deleteTask(task);

        return ResponseEntity.noContent().build();
    }

    private User getCurrentUser(
            Authentication authentication
    ) {

        String email = authentication.getName();

        return userService
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );
    }

    private TaskResponse toResponse(Task task) {

        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getCreatedAt()
        );
    }
}