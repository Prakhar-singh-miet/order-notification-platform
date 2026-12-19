package com.example.order.service.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record OrderRequest(
        @NotBlank(message="Customer name khali nhi ho skta") String customerName,
        @NotBlank(message="product khali nhi ho skta") String product,
        @Min(value=1,message="value 1 se kam nhi ho skti") int quantity

) {



}
