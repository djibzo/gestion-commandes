package com.gestioncommandes.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record OrderResponse(
        Long id,
        LocalDate date,
        Integer quantity,
        BigDecimal totalPrice,
        Long clientId
) {
}
