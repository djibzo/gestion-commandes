package com.gestioncommandes.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record OrderDetailRequest(
        @NotNull Long orderId,
        @NotNull Long productId,
        @NotNull @Positive Integer quantite,
        @DecimalMin(value = "0.01") BigDecimal prix
) {
}
