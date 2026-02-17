package com.example.taskmanager.controller;

import com.example.taskmanager.dto.ApiResponse;
import com.example.taskmanager.dto.TaskRequestDTO;
import com.example.taskmanager.dto.TaskResponseDTO;
import com.example.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private static final Logger log = Logger.getLogger(TaskController.class.getName());

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // POST /api/tasks — Create a new task
    @PostMapping
    public ResponseEntity<ApiResponse<TaskResponseDTO>> createTask(
            @Valid @RequestBody TaskRequestDTO requestDTO) {

        log.info("POST /api/tasks — Creating task: " + requestDTO.getTitle());
        TaskResponseDTO created = taskService.createTask(requestDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Task created successfully", created));
    }

    // GET /api/tasks — Get all tasks
    @GetMapping
    public ResponseEntity<ApiResponse<List<TaskResponseDTO>>> getAllTasks() {
        log.info("GET /api/tasks — Fetching all tasks");
        List<TaskResponseDTO> tasks = taskService.getAllTasks();
        String message = tasks.isEmpty() ? "No tasks found" : "Retrieved " + tasks.size() + " task(s)";
        return ResponseEntity.ok(ApiResponse.success(message, tasks));
    }

    // GET /api/tasks/{id} — Get task by ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TaskResponseDTO>> getTaskById(
            @PathVariable Long id) {

        log.info("GET /api/tasks/" + id);
        TaskResponseDTO task = taskService.getTaskById(id);
        return ResponseEntity.ok(ApiResponse.success("Task retrieved successfully", task));
    }

    // PUT /api/tasks/{id} — Update task
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TaskResponseDTO>> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequestDTO requestDTO) {

        log.info("PUT /api/tasks/" + id);
        TaskResponseDTO updated = taskService.updateTask(id, requestDTO);
        return ResponseEntity.ok(ApiResponse.success("Task updated successfully", updated));
    }

    // DELETE /api/tasks/{id} — Delete task
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteTask(
            @PathVariable Long id) {

        log.info("DELETE /api/tasks/" + id);
        taskService.deleteTask(id);
        return ResponseEntity.ok(ApiResponse.success("Task with ID " + id + " deleted successfully"));
    }
}
