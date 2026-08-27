package com.ijse.user_service.dto;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorResponse(
        int statusCode,
        String message,
        LocalDateTime timestamp,
        List<String> details
) {
    public ErrorResponse(int statusCode, String message, LocalDateTime timestamp) {
        this(statusCode, message, timestamp, List.of());
    }
}
