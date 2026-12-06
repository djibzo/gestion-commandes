package com.gestioncommandes.dto;

import java.math.BigDecimal;

public record OrderDetailResponse(
        Long id,
        BigDecimal prix,
        Integer quantite,
        Long orderId,
        Long productId
) {
}
