package com.gestioncommandes.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record OrderRequest(
        @NotNull LocalDate date,
        @NotNull Long clientId
) {
}
