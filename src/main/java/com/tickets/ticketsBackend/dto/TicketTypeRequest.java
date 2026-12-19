package com.tickets.ticketsBackend.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record TicketTypeRequest(
        @NotBlank(message = "name cannot be blank")
        @Size(max = 100, message = "name cannot be more than 100 characters")
        String name,

        @Size(max = 255, message = "description cannot be more than 255 characters")
        String description,

        @NotNull(message = "base price cannot be null")
        @DecimalMin(value = "0.00", message = "base price must be greater than or equal to 0.00")
        @Digits(integer = 10, fraction = 2, message = "base price must have 2 digits after the decimal point")
        BigDecimal basePrice,

        @NotNull(message = "total quantity cannot be null")
        @Min(value = 1, message = "total quantity must be greater than or equal to 1")
        Integer totalQuantity,

        @NotNull(message = "max per user cannot be null")
        @Min(value = 1, message = "max per user must be greater than or equal to 1")
        Integer maxPerUser
) {
}
