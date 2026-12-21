package com.tickets.ticketsBackend.dto;

import com.tickets.ticketsBackend.entity.EventStatus;
import jakarta.validation.constraints.NotNull;

public record EventStatusRequest(
        @NotNull(message = "status cannot be null")
        EventStatus status
) {
}
