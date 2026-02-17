package com.example.taskmanager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@EntityListeners(AuditingEntityListener.class)
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title must not be blank")
    @Size(min = 3, max = 150, message = "Title must be between 3 and 150 characters")
    @Column(name = "title", nullable = false, length = 150)
    private String title;

    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @NotNull(message = "Priority must not be null")
    @Enumerated(EnumType.STRING)
    @Column(name = "priority", nullable = false, length = 20)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private Status status = Status.PENDING;

    @Column(name = "due_date")
    private LocalDate dueDate;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    // ── Enums ──────────────────────────────────────────────────
    public enum Priority { HIGH, MEDIUM, LOW }
    public enum Status   { PENDING, IN_PROGRESS, COMPLETED }

    // ── Constructors ───────────────────────────────────────────
    public Task() {}

    public Task(Long id, String title, String description, Priority priority,
                Status status, LocalDate dueDate,
                LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id          = id;
        this.title       = title;
        this.description = description;
        this.priority    = priority;
        this.status      = status;
        this.dueDate     = dueDate;
        this.createdAt   = createdAt;
        this.updatedAt   = updatedAt;
    }

    // ── Getters ────────────────────────────────────────────────
    public Long          getId()          { return id; }
    public String        getTitle()       { return title; }
    public String        getDescription() { return description; }
    public Priority      getPriority()    { return priority; }
    public Status        getStatus()      { return status; }
    public LocalDate     getDueDate()     { return dueDate; }
    public LocalDateTime getCreatedAt()   { return createdAt; }
    public LocalDateTime getUpdatedAt()   { return updatedAt; }

    // ── Setters ────────────────────────────────────────────────
    public void setId(Long id)                   { this.id = id; }
    public void setTitle(String title)           { this.title = title; }
    public void setDescription(String desc)      { this.description = desc; }
    public void setPriority(Priority priority)   { this.priority = priority; }
    public void setStatus(Status status)         { this.status = status; }
    public void setDueDate(LocalDate dueDate)    { this.dueDate = dueDate; }
    public void setCreatedAt(LocalDateTime dt)   { this.createdAt = dt; }
    public void setUpdatedAt(LocalDateTime dt)   { this.updatedAt = dt; }

    @Override
    public String toString() {
        return "Task{id=" + id + ", title='" + title + "', priority=" + priority + ", status=" + status + "}";
    }
}
