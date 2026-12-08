package com.tickets.ticketsBackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record EventCategoryRequest(
        @NotBlank(message = "name cannot be blank")
        @Size(max = 255, message = "name cannot be more than 255 characters")
        String name,

        @NotBlank(message = "slug cannot be blank")
        @Size(max = 255, message = "slug cannot be more than 255 characters")
        @Pattern(regexp = "^[a-z0-9]+(-[a-z0-9]+)*$", message = "slug must be lowercase and contain only letters, numbers, and hyphens")
        String slug
) {
}
