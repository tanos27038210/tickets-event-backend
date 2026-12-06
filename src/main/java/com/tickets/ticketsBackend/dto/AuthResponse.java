package com.tickets.ticketsBackend.dto;

public record AuthResponse(
        String token,
        UserResponse user
) {
}
