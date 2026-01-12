package com.company.cutting_control.dto;

import java.time.LocalDateTime;

public class ErrorResponseDTO {

    private final boolean success;
    private final String message;
    private final LocalDateTime timestamp;

    public ErrorResponseDTO(String message) {
        this.success = false;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
