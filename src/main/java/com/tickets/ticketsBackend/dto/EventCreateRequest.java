package com.tickets.ticketsBackend.dto;

import com.tickets.ticketsBackend.entity.EventCategory;
import com.tickets.ticketsBackend.entity.EventStatus;
import com.tickets.ticketsBackend.entity.User;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public record EventRequest(
        @NotNull(message = "category id cannot be blank")
        Long category,

        @NotBlank(message = "title cannot be blank")
        @Size(max = 150, message = "title cannot be more than 150 characters")
        String title,

        String description,

        @Size(max = 150, message = "venue name cannot be more than 150 characters")
        String venueName,

        @Size(max = 100, message = "city cannot be more than 100 characters")
        String city,

        @Size(max = 255, message = "address cannot be more than 255 characters")
        String address,

        @NotNull(message = "start date time cannot be null")
        @Future(message = "start date time must be in the future")
        LocalDateTime startDateTime,

        @NotNull(message = "end date time cannot be null")
        LocalDateTime endDateTime
) {
    @AssertTrue(message = "end date time must be after start date time")
    public boolean isEndDateTimeAfterStartDateTime() {
        if (startDateTime == null || endDateTime == null) {
            return true;
        }
        return endDateTime.isAfter(startDateTime);
    }
}
