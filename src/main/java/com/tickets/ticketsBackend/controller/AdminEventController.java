package com.tickets.ticketsBackend.controller;

import com.tickets.ticketsBackend.dto.EventCreateRequest;
import com.tickets.ticketsBackend.dto.EventResponse;
import com.tickets.ticketsBackend.dto.EventStatusRequest;
import com.tickets.ticketsBackend.dto.EventUpdateRequest;
import com.tickets.ticketsBackend.entity.User;
import com.tickets.ticketsBackend.service.EventService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/events")
public class AdminEventController {
    private final EventService eventService;

    public AdminEventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public ResponseEntity<EventResponse> createEvent(
            @Valid @RequestBody EventCreateRequest request,
            @AuthenticationPrincipal User currentUser) {
        EventResponse created = eventService.createEvent(request, currentUser);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

//    @GetMapping("/")
//    public List<EventResponse> getEvents() {
//        return eventService.getAllEvents();
//    }
//
    @PutMapping("/{id}")
    public ResponseEntity<EventResponse> updateEvent(@PathVariable Long id,
                                                     @RequestBody @Valid EventUpdateRequest request) {
        EventResponse updated = eventService.updateEvent(id, request);
        return ResponseEntity.ok(updated);
    }
//
//    @DeleteMapping("/")
//    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
//        eventService.deleteEvent(id);
//        return ResponseEntity.noContent().build();
//    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<EventResponse> changeStatus(@PathVariable Long id,
                                                      @RequestBody @Valid EventStatusRequest request) {
        return ResponseEntity.ok(eventService.changeStatus(id, request));
    }
}
