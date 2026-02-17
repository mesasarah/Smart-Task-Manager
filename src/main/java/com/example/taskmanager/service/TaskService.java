package com.example.taskmanager.service;

import com.example.taskmanager.dto.TaskRequestDTO;
import com.example.taskmanager.dto.TaskResponseDTO;

import java.util.List;

/**
 * Service interface defining the contract for all task business operations.
 * Programming to an interface ensures loose coupling and testability.
 */
public interface TaskService {

    /**
     * Creates a new task from the given request data.
     *
     * @param requestDTO the task creation payload
     * @return the created task as a response DTO
     */
    TaskResponseDTO createTask(TaskRequestDTO requestDTO);

    /**
     * Retrieves all tasks stored in the system.
     *
     * @return list of all tasks
     */
    List<TaskResponseDTO> getAllTasks();

    /**
     * Retrieves a single task by its unique identifier.
     *
     * @param id the task ID
     * @return the matching task
     * @throws com.example.taskmanager.exception.TaskNotFoundException if not found
     */
    TaskResponseDTO getTaskById(Long id);

    /**
     * Updates an existing task with new values.
     * Only non-null fields in the request will be applied (partial update support).
     *
     * @param id         the task ID to update
     * @param requestDTO the update payload
     * @return the updated task
     * @throws com.example.taskmanager.exception.TaskNotFoundException if not found
     */
    TaskResponseDTO updateTask(Long id, TaskRequestDTO requestDTO);

    /**
     * Permanently deletes a task by ID.
     *
     * @param id the task ID to delete
     * @throws com.example.taskmanager.exception.TaskNotFoundException if not found
     */
    void deleteTask(Long id);
}
