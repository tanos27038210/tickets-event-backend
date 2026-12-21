package com.tickets.ticketsBackend.dto;

import com.tickets.ticketsBackend.entity.Event;

import java.util.List;

public record EventDetailsResponse(
        EventResponse event,
        List<TicketTypeResponse> ticketTypes
) {
//    public static EventDetailsResponse from(Event event) {
//        return new EventDetailsResponse(
//                event.getId(),
//                event.ge
//        );
//    }
}
