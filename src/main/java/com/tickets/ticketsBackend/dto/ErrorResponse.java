package com.tickets.ticketsBackend.dto;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

public record ErrorResponse(
        LocalDateTime timestamp,
        int status,
        String errorCode,
        String message,
        List<FieldErrorDetails> fieldErrors
) {
    public record FieldErrorDetails(
            String field,
            String message
    ) {
    }

    public static ErrorResponse of(int status, String errorCode, String message) {
        return new ErrorResponse(
                LocalDateTime.now(),
                status,
                errorCode,
                message,
                Collections.emptyList()
        );
    }

    public static ErrorResponse of(int status, String errorCode, String message, List<FieldErrorDetails> fieldErrors) {
        return new ErrorResponse(
                LocalDateTime.now(),
                status,
                errorCode,
                message,
                fieldErrors == null ? Collections.emptyList() : fieldErrors
        );
    }
}
