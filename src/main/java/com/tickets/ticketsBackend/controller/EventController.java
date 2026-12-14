package com.tickets.ticketsBackend.controller;

import com.tickets.ticketsBackend.dto.EventResponse;
import com.tickets.ticketsBackend.dto.PageResponse;
import com.tickets.ticketsBackend.service.EventService;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping
    public PageResponse<EventResponse> getEvents(@RequestParam(defaultValue = "0") int page,
                                                 @RequestParam(defaultValue = "10") int limit,
                                                 @RequestParam(required = false) String city) {
        return eventService.getPublishedEvents(page, limit, city);
    }
}
