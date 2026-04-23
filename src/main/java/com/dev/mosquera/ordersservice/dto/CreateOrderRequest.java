package com.dev.mosquera.ordersservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateOrderRequest {
    @NotBlank
    private String customerId;

    @NotNull
    @Positive
    private BigDecimal total;
}
