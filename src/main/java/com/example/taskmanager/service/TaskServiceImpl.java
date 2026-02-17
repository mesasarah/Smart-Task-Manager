package com.example.taskmanager.service;

import com.example.taskmanager.dto.TaskRequestDTO;
import com.example.taskmanager.dto.TaskResponseDTO;
import com.example.taskmanager.exception.TaskNotFoundException;
import com.example.taskmanager.model.Task;
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Service
@Transactional
public class TaskServiceImpl implements TaskService {

    private static final Logger log = Logger.getLogger(TaskServiceImpl.class.getName());

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // ── CREATE ─────────────────────────────────────────────────
    @Override
    public TaskResponseDTO createTask(TaskRequestDTO requestDTO) {
        log.info("Creating new task: " + requestDTO.getTitle());

        Task task = mapToEntity(requestDTO);

        if (task.getStatus() == null) {
            task.setStatus(Task.Status.PENDING);
        }

        Task savedTask = taskRepository.save(task);
        log.info("Task created with ID: " + savedTask.getId());
        return TaskResponseDTO.fromEntity(savedTask);
    }

    // ── READ ALL ───────────────────────────────────────────────
    @Override
    @Transactional(readOnly = true)
    public List<TaskResponseDTO> getAllTasks() {
        log.info("Fetching all tasks");
        List<Task> tasks = taskRepository.findAll();
        log.info("Found " + tasks.size() + " tasks");
        return tasks.stream()
                .map(TaskResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    // ── READ BY ID ─────────────────────────────────────────────
    @Override
    @Transactional(readOnly = true)
    public TaskResponseDTO getTaskById(Long id) {
        log.info("Fetching task with ID: " + id);
        Task task = findTaskByIdOrThrow(id);
        return TaskResponseDTO.fromEntity(task);
    }

    // ── UPDATE ─────────────────────────────────────────────────
    @Override
    public TaskResponseDTO updateTask(Long id, TaskRequestDTO requestDTO) {
        log.info("Updating task with ID: " + id);
        Task existingTask = findTaskByIdOrThrow(id);
        applyUpdates(existingTask, requestDTO);
        Task updatedTask = taskRepository.save(existingTask);
        log.info("Task updated. ID: " + updatedTask.getId() + ", Title: " + updatedTask.getTitle());
        return TaskResponseDTO.fromEntity(updatedTask);
    }

    // ── DELETE ─────────────────────────────────────────────────
    @Override
    public void deleteTask(Long id) {
        log.info("Deleting task with ID: " + id);
        Task task = findTaskByIdOrThrow(id);
        taskRepository.delete(task);
        log.info("Task with ID: " + id + " deleted successfully");
    }

    // ── Helpers ────────────────────────────────────────────────
    private Task findTaskByIdOrThrow(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    private Task mapToEntity(TaskRequestDTO dto) {
        Task task = new Task();
        task.setTitle(dto.getTitle().trim());
        task.setDescription(dto.getDescription() != null ? dto.getDescription().trim() : null);
        task.setPriority(dto.getPriority());
        task.setStatus(dto.getStatus() != null ? dto.getStatus() : Task.Status.PENDING);
        task.setDueDate(dto.getDueDate());
        return task;
    }

    private void applyUpdates(Task task, TaskRequestDTO dto) {
        if (dto.getTitle() != null && !dto.getTitle().isBlank()) {
            task.setTitle(dto.getTitle().trim());
        }
        if (dto.getDescription() != null) {
            task.setDescription(dto.getDescription().trim());
        }
        if (dto.getPriority() != null) {
            task.setPriority(dto.getPriority());
        }
        if (dto.getStatus() != null) {
            task.setStatus(dto.getStatus());
        }
        if (dto.getDueDate() != null) {
            task.setDueDate(dto.getDueDate());
        }
    }
}
