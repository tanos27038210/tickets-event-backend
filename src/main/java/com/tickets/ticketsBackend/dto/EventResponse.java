package com.tickets.ticketsBackend.dto;

import com.tickets.ticketsBackend.entity.Event;
import com.tickets.ticketsBackend.entity.EventStatus;

import java.time.LocalDateTime;

public record EventResponse(
        Long id,
        EventCategoryResponse category,
        String createdByName,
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
                EventCategoryResponse.from(event.getCategory()),
                event.getCreatedBy().getFullName(),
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
