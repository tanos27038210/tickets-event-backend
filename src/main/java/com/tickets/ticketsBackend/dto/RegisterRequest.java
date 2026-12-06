package com.tickets.ticketsBackend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "email cannot be blank")
        @Size(max = 100, message = "email cannot be more than 100 characters")
        @Email(message = "email format is invalid")
        String email,

        @NotBlank(message = "password cannot be empty")
        @Size(min = 8, max = 72, message = "password must be between 8 and 72 characters")
        String password,

        @NotBlank(message = "full name cannot be blank")
        @Size(max = 150, message = "full name cannot be more than 150 characters")
        String fullName,

        @Pattern(regexp = "^\\+?[0-9][0-9()\\s-]{4,49}$", message = "wrong number")
        String phone
) {
    public RegisterRequest {
        if (phone != null) {
            phone = phone.trim();
            if (phone.isEmpty()) {
                phone = null;
            }
        }
    }
}
