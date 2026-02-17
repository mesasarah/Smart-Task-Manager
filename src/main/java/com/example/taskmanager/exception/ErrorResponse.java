package com.example.taskmanager.exception;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {

    private int                  status;
    private String               error;
    private String               message;
    private String               path;
    private LocalDateTime        timestamp;
    private Map<String, String>  validationErrors;

    public ErrorResponse() {
        this.timestamp = LocalDateTime.now();
    }

    // ── Getters ────────────────────────────────────────────────
    public int                 getStatus()           { return status; }
    public String              getError()            { return error; }
    public String              getMessage()          { return message; }
    public String              getPath()             { return path; }
    public LocalDateTime       getTimestamp()        { return timestamp; }
    public Map<String, String> getValidationErrors() { return validationErrors; }

    // ── Setters ────────────────────────────────────────────────
    public void setStatus(int status)                              { this.status = status; }
    public void setError(String error)                             { this.error = error; }
    public void setMessage(String message)                         { this.message = message; }
    public void setPath(String path)                               { this.path = path; }
    public void setTimestamp(LocalDateTime timestamp)              { this.timestamp = timestamp; }
    public void setValidationErrors(Map<String, String> errors)    { this.validationErrors = errors; }

    // ── Static builder helper ──────────────────────────────────
    public static ErrorResponseBuilder builder() { return new ErrorResponseBuilder(); }

    public static class ErrorResponseBuilder {
        private final ErrorResponse response = new ErrorResponse();

        public ErrorResponseBuilder status(int status)                           { response.setStatus(status);           return this; }
        public ErrorResponseBuilder error(String error)                          { response.setError(error);             return this; }
        public ErrorResponseBuilder message(String message)                      { response.setMessage(message);         return this; }
        public ErrorResponseBuilder path(String path)                            { response.setPath(path);               return this; }
        public ErrorResponseBuilder validationErrors(Map<String, String> errors) { response.setValidationErrors(errors); return this; }
        public ErrorResponse build()                                             { return response; }
    }
}
