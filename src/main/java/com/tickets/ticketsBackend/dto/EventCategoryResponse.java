package com.tickets.ticketsBackend.dto;

import com.tickets.ticketsBackend.entity.EventCategory;

import java.time.LocalDateTime;

public record EventCategoryResponse(
        Long id,
        String name,
        String slug,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static EventCategoryResponse from(EventCategory eventCategory) {
        return new EventCategoryResponse(
               eventCategory.getId(),
                eventCategory.getName(),
                eventCategory.getSlug(),
                eventCategory.getCreatedAt(),
                eventCategory.getUpdatedAt()
        );
    }
}
