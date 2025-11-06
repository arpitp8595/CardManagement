package com.employee.entity;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Builder
@Data
public class AuthorizeResponse {
    private String status;
    private String message;
    private Instant timestamp;

    public AuthorizeResponse(String status, String message, Instant timestamp) {
        this.status = status;
        this.message = message;
        this.timestamp = timestamp;
    }

    // Getters and Setters
    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public Instant getTimestamp() { return timestamp; }

    public void setStatus(String status) { this.status = status; }
    public void setMessage(String message) { this.message = message; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
