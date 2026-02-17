package com.example.taskmanager.dto;

import com.example.taskmanager.model.Task;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class TaskRequestDTO {

    @NotBlank(message = "Title is required and must not be blank")
    @Size(min = 3, max = 150, message = "Title must be between 3 and 150 characters")
    private String title;

    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    private String description;

    @NotNull(message = "Priority is required (HIGH, MEDIUM, LOW)")
    private Task.Priority priority;

    private Task.Status status;

    private LocalDate dueDate;

    // ── Constructors ───────────────────────────────────────────
    public TaskRequestDTO() {}

    public TaskRequestDTO(String title, String description, Task.Priority priority,
                          Task.Status status, LocalDate dueDate) {
        this.title       = title;
        this.description = description;
        this.priority    = priority;
        this.status      = status;
        this.dueDate     = dueDate;
    }

    // ── Getters ────────────────────────────────────────────────
    public String        getTitle()       { return title; }
    public String        getDescription() { return description; }
    public Task.Priority getPriority()    { return priority; }
    public Task.Status   getStatus()      { return status; }
    public LocalDate     getDueDate()     { return dueDate; }

    // ── Setters ────────────────────────────────────────────────
    public void setTitle(String title)             { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setPriority(Task.Priority priority){ this.priority = priority; }
    public void setStatus(Task.Status status)      { this.status = status; }
    public void setDueDate(LocalDate dueDate)      { this.dueDate = dueDate; }
}
