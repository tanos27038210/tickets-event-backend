package com.tickets.ticketsBackend.dto;

import com.tickets.ticketsBackend.entity.Event;
import com.tickets.ticketsBackend.entity.EventCategory;
import com.tickets.ticketsBackend.entity.EventStatus;
import com.tickets.ticketsBackend.entity.User;

import java.time.LocalDateTime;

public record EventResponse(
        Long id,
        EventCategory category,
        User createdBy,
        String title,
        String description,
        String venueName,
        String city,
        String address,
        LocalDateTime startDateTime,
        LocalDateTime endDateTime,
        String imageUrl,
        EventStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static EventResponse from(Event event) {
        return new EventResponse(
                event.getId(),
                event.getCategory(),
                event.getCreatedBy(),
                event.getTitle(),
                event.getDescription(),
                event.getVenueName(),
                event.getCity(),
                event.getAddress(),
                event.getStartDateTime(),
                event.getEndDateTime(),
                event.getImageUrl(),
                event.getStatus(),
                event.getCreatedAt(),
                event.getUpdatedAt()
        );
    }
}
