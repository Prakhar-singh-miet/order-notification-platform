package com.example.order.service.dto;

public record PaymentRequest(
        Long orderId,
        int amount
) {
}
