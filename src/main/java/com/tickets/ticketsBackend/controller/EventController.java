package com.tickets.ticketsBackend.controller;

import com.tickets.ticketsBackend.dto.EventDetailsResponse;
import com.tickets.ticketsBackend.dto.EventResponse;
import com.tickets.ticketsBackend.dto.PageResponse;
import com.tickets.ticketsBackend.service.EventService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.annotation.RequestScope;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/events")
public class EventController {
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/{id}")
    public EventDetailsResponse getPublishedById(@PathVariable Long id) {
        return eventService.getPublishedById(id);
    }

    @GetMapping
    public PageResponse<EventResponse> getEvents(@RequestParam(defaultValue = "0") int page,
                                                 @RequestParam(defaultValue = "10") int limit,
                                                 @RequestParam(required = false) String city,
                                                 @RequestParam(required = false) Long categoryId,
                                                 @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateFrom,
                                                 @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateTo,
                                                 @RequestParam(required = false) String search) {
        return eventService.getPublishedEvents(page, limit, city, categoryId, dateFrom, dateTo, search);

    }
}
