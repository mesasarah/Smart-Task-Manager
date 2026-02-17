package com.example.taskmanager.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private boolean       success;
    private String        message;
    private T             data;
    private LocalDateTime timestamp;

    // ── Constructors ───────────────────────────────────────────
    public ApiResponse() {
        this.timestamp = LocalDateTime.now();
    }

    public ApiResponse(boolean success, String message, T data) {
        this.success   = success;
        this.message   = message;
        this.data      = data;
        this.timestamp = LocalDateTime.now();
    }

    // ── Static factory methods ─────────────────────────────────
    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, message, data);
    }

    public static <T> ApiResponse<T> success(String message) {
        return new ApiResponse<>(true, message, null);
    }

    public static <T> ApiResponse<T> failure(String message) {
        return new ApiResponse<>(false, message, null);
    }

    // ── Getters ────────────────────────────────────────────────
    public boolean       isSuccess()   { return success; }
    public String        getMessage()  { return message; }
    public T             getData()     { return data; }
    public LocalDateTime getTimestamp(){ return timestamp; }

    // ── Setters ────────────────────────────────────────────────
    public void setSuccess(boolean success)        { this.success = success; }
    public void setMessage(String message)         { this.message = message; }
    public void setData(T data)                    { this.data = data; }
    public void setTimestamp(LocalDateTime ts)     { this.timestamp = ts; }
}
