package com.tickets.ticketsBackend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest(
        @NotBlank(message = "email cannot be blank")
        @Size(max = 100, message = "email cannot be more than 100 characters")
        @Email(message = "email format is invalid")
        String email,

        @NotBlank(message = "password cannot be blank")
        @Size(min = 8, message = "password must be at least 8 characters")
        String password
) {
}
