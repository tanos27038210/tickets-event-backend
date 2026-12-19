package com.tickets.ticketsBackend.service;

import com.tickets.ticketsBackend.dto.TicketTypeRequest;
import com.tickets.ticketsBackend.dto.TicketTypeResponse;
import com.tickets.ticketsBackend.entity.Event;
import com.tickets.ticketsBackend.entity.EventStatus;
import com.tickets.ticketsBackend.entity.TicketType;
import com.tickets.ticketsBackend.exception.ConflictException;
import com.tickets.ticketsBackend.exception.ResourceNotFoundException;
import com.tickets.ticketsBackend.repository.EventRepository;
import com.tickets.ticketsBackend.repository.TicketTypeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class TicketTypeService {
    private final TicketTypeRepository ticketTypeRepository;
    private final EventRepository eventRepository;

    public TicketTypeService(TicketTypeRepository ticketTypeRepository,
                             EventRepository eventRepository) {
        this.ticketTypeRepository = ticketTypeRepository;
        this.eventRepository = eventRepository;
    }

    private Event getEventOrThrow(Long eventId) {
        return eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
    }

    @Transactional
    public TicketTypeResponse createTicketType(Long eventId, TicketTypeRequest request) {
        Event event = getEventOrThrow(eventId);

        if (event.getStatus() == EventStatus.CANCELLED || event.getStatus() == EventStatus.COMPLETED) {
            throw new ConflictException("You cannot create ticket type in status " + event.getStatus());
        }

        TicketType createTicketType = new TicketType();
        createTicketType.setEvent(event);
        createTicketType.setName(request.name());
        createTicketType.setDescription(request.description());
        createTicketType.setBasePrice(request.basePrice());
        createTicketType.setTotalQuantity(request.totalQuantity());
        createTicketType.setMaxPerUser(request.maxPerUser() != null ? request.maxPerUser() : 10);
        createTicketType.setAvailableQuantity(request.totalQuantity());
        createTicketType.setActive(true);

        TicketType saved = ticketTypeRepository.save(createTicketType);

        return TicketTypeResponse.from(saved);
    }

    public List<TicketTypeResponse> getTicketTypesByEventId(Long eventId) {
        getEventOrThrow(eventId);

        return ticketTypeRepository.findByEventId(eventId)
                .stream()
                .map(TicketTypeResponse::from)
                .toList();
    }

    @Transactional
    public TicketTypeResponse updateTicketType(Long ticketTypeId,
                                               TicketTypeRequest request) {

        TicketType ticketType = ticketTypeRepository.findById(ticketTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket type not found"));

        int sold = ticketType.getTotalQuantity() - ticketType.getAvailableQuantity();
        if (request.totalQuantity() < sold) {
            throw new ConflictException("Total quantity cannot be less than sold tickets");
        }

        int newAvailable = request.totalQuantity() - sold;

        ticketType.setName(request.name());
        ticketType.setDescription(request.description());
        ticketType.setBasePrice(request.basePrice());
        ticketType.setTotalQuantity(request.totalQuantity());
        ticketType.setMaxPerUser(request.maxPerUser());
        ticketType.setAvailableQuantity(newAvailable);

        return TicketTypeResponse.from(ticketType);
    }

    @Transactional
    public TicketTypeResponse setActive(Long id, boolean active) {
        TicketType ticketType = ticketTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket type not found"));

        ticketType.setActive(active);

        return TicketTypeResponse.from(ticketType);
    }
}
