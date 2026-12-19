package com.example.order.service.exception;

public record ErrorResponse(
        int status,
        String error,
        String message
) {
}
