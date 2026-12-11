package com.tickets.ticketsBackend.controller;

import com.tickets.ticketsBackend.dto.EventResponse;
import com.tickets.ticketsBackend.service.EventService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/events")
public class EventController {
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/{id}")
    public EventResponse getPublishedById(@PathVariable Long id) {
        return eventService.getPublishedById(id);
    }
}
