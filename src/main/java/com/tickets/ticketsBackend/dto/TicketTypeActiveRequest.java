package com.tickets.ticketsBackend.dto;

import jakarta.validation.constraints.NotNull;

public record TicketTypeActiveRequest(
        @NotNull(message = "active cannot be null")
        Boolean active
) {
}
