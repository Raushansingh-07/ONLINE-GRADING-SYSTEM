package com.college.gradingsystem.exception;

import java.time.LocalDateTime;
import java.util.List;

public class ErrorResponse {
    private int status;
    private String error;
    private String message;
    private String path;
    private LocalDateTime timestamp = LocalDateTime.now();
    private List<String> fieldErrors;

    public ErrorResponse() {}

    public ErrorResponse(int status, String error, String message, String path, LocalDateTime timestamp, List<String> fieldErrors) {
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
        this.timestamp = timestamp != null ? timestamp : LocalDateTime.now();
        this.fieldErrors = fieldErrors;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private int status;
        private String error;
        private String message;
        private String path;
        private LocalDateTime timestamp = LocalDateTime.now();
        private List<String> fieldErrors;

        public Builder status(int status) { this.status = status; return this; }
        public Builder error(String error) { this.error = error; return this; }
        public Builder message(String message) { this.message = message; return this; }
        public Builder path(String path) { this.path = path; return this; }
        public Builder timestamp(LocalDateTime timestamp) { this.timestamp = timestamp; return this; }
        public Builder fieldErrors(List<String> fieldErrors) { this.fieldErrors = fieldErrors; return this; }

        public ErrorResponse build() {
            return new ErrorResponse(status, error, message, path, timestamp, fieldErrors);
        }
    }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
    public String getError() { return error; }
    public void setError(String error) { this.error = error; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public List<String> getFieldErrors() { return fieldErrors; }
    public void setFieldErrors(List<String> fieldErrors) { this.fieldErrors = fieldErrors; }
}
