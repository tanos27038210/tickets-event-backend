package com.tickets.ticketsBackend.dto;

import com.tickets.ticketsBackend.entity.Event;

import java.util.List;

public record EventDetailsResponse(
        EventResponse event,
        List<TicketTypeResponse> ticketTypes
) {
}
