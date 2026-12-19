package com.example.order.service.dto;

public record PaymentResponse(
        Long orderId,
        String status
)
{

}
