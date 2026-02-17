package com.example.taskmanager.dto;

import com.example.taskmanager.model.Task;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class TaskResponseDTO {

    private Long             id;
    private String           title;
    private String           description;
    private Task.Priority    priority;
    private Task.Status      status;
    private LocalDate        dueDate;
    private LocalDateTime    createdAt;
    private LocalDateTime    updatedAt;

    // ── Constructors ───────────────────────────────────────────
    public TaskResponseDTO() {}

    public TaskResponseDTO(Long id, String title, String description,
                           Task.Priority priority, Task.Status status,
                           LocalDate dueDate, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id          = id;
        this.title       = title;
        this.description = description;
        this.priority    = priority;
        this.status      = status;
        this.dueDate     = dueDate;
        this.createdAt   = createdAt;
        this.updatedAt   = updatedAt;
    }

    // ── Factory method ─────────────────────────────────────────
    public static TaskResponseDTO fromEntity(Task task) {
        TaskResponseDTO dto = new TaskResponseDTO();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setPriority(task.getPriority());
        dto.setStatus(task.getStatus());
        dto.setDueDate(task.getDueDate());
        dto.setCreatedAt(task.getCreatedAt());
        dto.setUpdatedAt(task.getUpdatedAt());
        return dto;
    }

    // ── Getters ────────────────────────────────────────────────
    public Long          getId()          { return id; }
    public String        getTitle()       { return title; }
    public String        getDescription() { return description; }
    public Task.Priority getPriority()    { return priority; }
    public Task.Status   getStatus()      { return status; }
    public LocalDate     getDueDate()     { return dueDate; }
    public LocalDateTime getCreatedAt()   { return createdAt; }
    public LocalDateTime getUpdatedAt()   { return updatedAt; }

    // ── Setters ────────────────────────────────────────────────
    public void setId(Long id)                        { this.id = id; }
    public void setTitle(String title)                { this.title = title; }
    public void setDescription(String description)    { this.description = description; }
    public void setPriority(Task.Priority priority)   { this.priority = priority; }
    public void setStatus(Task.Status status)         { this.status = status; }
    public void setDueDate(LocalDate dueDate)         { this.dueDate = dueDate; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
