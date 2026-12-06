package com.gestioncommandes.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ClientRequest(
        @NotBlank @Size(max = 80) String firstname,
        @NotBlank @Size(max = 80) String lastname,
        @NotBlank @Email @Size(max = 180) String email
) {
}
