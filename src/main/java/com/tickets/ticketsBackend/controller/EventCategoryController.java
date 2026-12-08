package com.tickets.ticketsBackend.controller;

import com.tickets.ticketsBackend.dto.EventCategoryResponse;
import com.tickets.ticketsBackend.service.EventCategoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EventCategoryController {
    private final EventCategoryService eventCategoryService;

    public EventCategoryController(EventCategoryService eventCategoryService) {
        this.eventCategoryService = eventCategoryService;
    }

    @GetMapping("/api/categories")
    public List<EventCategoryResponse> getEventCategories() {
        return eventCategoryService.getAllEventCategories();
    }
}
