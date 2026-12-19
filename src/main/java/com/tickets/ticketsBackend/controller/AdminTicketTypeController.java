package com.tickets.ticketsBackend.controller;

import com.tickets.ticketsBackend.dto.TicketTypeActiveRequest;
import com.tickets.ticketsBackend.dto.TicketTypeRequest;
import com.tickets.ticketsBackend.dto.TicketTypeResponse;
import com.tickets.ticketsBackend.entity.TicketType;
import com.tickets.ticketsBackend.service.TicketTypeService;
import jakarta.validation.Path;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/admin")
public class AdminTicketTypeController {
    private final TicketTypeService ticketTypeService;

    public AdminTicketTypeController(TicketTypeService ticketTypeService) {
        this.ticketTypeService = ticketTypeService;
    }

    @PostMapping("events/{eventId}/ticket-types")
    public ResponseEntity<TicketTypeResponse> createTicketType(@PathVariable Long eventId,
                                                               @Valid @RequestBody TicketTypeRequest request) {
        TicketTypeResponse created = ticketTypeService.createTicketType(eventId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/ticket-types/{id}")
    public List<TicketTypeResponse> getTicketTypesByEventId(@PathVariable Long id) {
        return ticketTypeService.getTicketTypesByEventId(id);
    }

    @PutMapping("/ticket-types/{id}")
    public ResponseEntity<TicketTypeResponse> updateTicketType(@PathVariable Long id,
                                                               @Valid @RequestBody TicketTypeRequest request) {
        TicketTypeResponse updated = ticketTypeService.updateTicketType(id, request);
        return ResponseEntity.ok(updated);
    }

    @PatchMapping("/ticket-types/{id}/active")
    public ResponseEntity<TicketTypeResponse> setActive(@PathVariable Long id,
                                                                     @Valid  @RequestBody TicketTypeActiveRequest request) {
        return ResponseEntity.ok(ticketTypeService.setActive(id, request.active()));
    }
}
