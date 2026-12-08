package com.tickets.ticketsBackend.controller;

import com.tickets.ticketsBackend.dto.EventCategoryRequest;
import com.tickets.ticketsBackend.dto.EventCategoryResponse;
import com.tickets.ticketsBackend.service.EventCategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/")
public class AdminController {
    private final EventCategoryService eventCategoryService;

    public AdminController(EventCategoryService eventCategoryService) {
        this.eventCategoryService = eventCategoryService;
    }

    @PostMapping("admin/categories")
    public ResponseEntity<EventCategoryResponse> createEventCategory
            (@Valid @RequestBody EventCategoryRequest request) {
        EventCategoryResponse created = eventCategoryService.createEventCategory(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/admin/categories/{id}")
    public ResponseEntity<EventCategoryResponse> updateEventCategory(
            @PathVariable Long id,
            @Valid @RequestBody EventCategoryRequest request) {
        EventCategoryResponse updated = eventCategoryService.updateEventCategory(id, request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/categories/{id}")
    public ResponseEntity<Void> deleteEventCategory(@PathVariable Long id) {
        eventCategoryService.deleteEventCategory(id);
        return ResponseEntity.noContent().build();
    }
}
