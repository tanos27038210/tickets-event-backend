package com.tickets.ticketsBackend.dto;

import com.tickets.ticketsBackend.entity.TicketType;

import java.math.BigDecimal;

public record TicketTypeResponse(
        Long id,
        Long eventId,
        String name,
        String description,
        BigDecimal basePrice,
        Integer totalQuantity,
        Integer availableQuantity,
        Integer maxPerUser,
        Boolean active
) {
    public static TicketTypeResponse from(TicketType ticketType) {
        return new TicketTypeResponse(
                ticketType.getId(),
                ticketType.getEvent().getId(),
                ticketType.getName(),
                ticketType.getDescription(),
                ticketType.getBasePrice(),
                ticketType.getTotalQuantity(),
                ticketType.getAvailableQuantity(),
                ticketType.getMaxPerUser(),
                ticketType.getActive()
        );
    }
}
