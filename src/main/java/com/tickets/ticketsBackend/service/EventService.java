package com.tickets.ticketsBackend.service;

import com.tickets.ticketsBackend.repository.TicketTypeRepository;
import com.tickets.ticketsBackend.specification.EventSpecifications;
import com.tickets.ticketsBackend.dto.*;
import com.tickets.ticketsBackend.entity.Event;
import com.tickets.ticketsBackend.entity.EventCategory;
import com.tickets.ticketsBackend.entity.EventStatus;
import com.tickets.ticketsBackend.entity.User;
import com.tickets.ticketsBackend.exception.ConflictException;
import com.tickets.ticketsBackend.exception.ResourceNotFoundException;
import com.tickets.ticketsBackend.repository.EventCategoryRepository;
import com.tickets.ticketsBackend.repository.EventRepository;
import org.springframework.beans.factory.ListableBeanFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class EventService {
    private final EventRepository eventRepository;
    private final EventCategoryRepository eventCategoryRepository;
    private final TicketTypeRepository ticketTypeRepository;

    public EventService(EventRepository eventRepository,
                        EventCategoryRepository eventCategoryRepository,
                        TicketTypeRepository ticketTypeRepository, ListableBeanFactory listableBeanFactory) {
        this.eventRepository = eventRepository;
        this.eventCategoryRepository = eventCategoryRepository;
        this.ticketTypeRepository = ticketTypeRepository;
    }

    @Transactional
    public EventResponse createEvent(EventCreateRequest request,
                                     User currentUser) {
        EventCategory category = eventCategoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        Event create = new Event();
        create.setCategory(category);
        create.setCreatedBy(currentUser);
        create.setTitle(request.title().trim());
        create.setDescription(trimmedOrNull(request.description()));
        create.setVenueName(trimmedOrNull(request.venueName()));
        create.setCity(trimmedOrNull(request.city()));
        create.setAddress(trimmedOrNull(request.address()));
        create.setStartDateTime(request.startDateTime());
        create.setEndDateTime(request.endDateTime());
        create.setStatus(EventStatus.DRAFT);

        Event saved = eventRepository.save(create);

        return EventResponse.from(saved);
    }


    public EventResponse getEventById(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        return EventResponse.from(event);
    }

    public EventDetailsResponse getPublishedById(Long id) {
        Event event = eventRepository.findById(id)
                .filter(e -> e.getStatus() == EventStatus.PUBLISHED)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

        List<TicketTypeResponse> ticketTypes = ticketTypeRepository.findByEventIdAndActiveTrue(event.getId())
                .stream()
                .map(TicketTypeResponse::from)
                .toList();

        EventDetailsResponse eventDetailsResponse = new EventDetailsResponse(
                EventResponse.from(event),
                ticketTypes
        );

        return eventDetailsResponse;
    }

    public PageResponse<EventResponse> getPublishedEvents(
            int page,
            int limit,
            String city,
            Long categoryId,
            LocalDateTime dateFrom,
            LocalDateTime dateTo,
            String search) {

        int safePage = Math.max(page, 0);
        int safeLimit = Math.min(Math.max(limit, 1), 50);

        Pageable pageable = PageRequest.of(
                safePage,
                safeLimit,
                Sort.by("startDateTime")
                        .ascending());

        Specification<Event> spec = EventSpecifications.hasStatus(EventStatus.PUBLISHED);

        if (city != null && !city.isBlank()) {
            spec = spec.and(EventSpecifications.hasCity(city.trim()));
        }
        if (categoryId != null) {
            spec = spec.and(EventSpecifications.hasCategory(categoryId));
        }
        if (dateFrom != null) {
            spec = spec.and(EventSpecifications.startsFrom(dateFrom));
        }
        if (dateTo != null) {
            spec = spec.and(EventSpecifications.startsTo(dateTo));
        }
        if (search != null && !search.isBlank()) {
            spec = spec.and(EventSpecifications.matchesKeyword(search.trim()));
        }
        Page<Event> events = eventRepository.findAll(spec, pageable);

        return PageResponse.from(events.map(EventResponse::from));
    }

    @Transactional
    public EventResponse updateEvent(Long id,
                                     EventUpdateRequest request) {
        Event updateEvent = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

        if (updateEvent.getStatus() == EventStatus.CANCELLED || updateEvent.getStatus() == EventStatus.COMPLETED) {
            throw new ConflictException("Event cannot be edited in status " + updateEvent.getStatus());
        }

        EventCategory category = eventCategoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        updateEvent.setCategory(category);
        updateEvent.setTitle(request.title().trim());
        updateEvent.setDescription(trimmedOrNull(request.description()));
        updateEvent.setVenueName(trimmedOrNull(request.venueName()));
        updateEvent.setCity(trimmedOrNull(request.city()));
        updateEvent.setAddress(trimmedOrNull(request.address()));
        updateEvent.setStartDateTime(request.startDateTime());
        updateEvent.setEndDateTime(request.endDateTime());

        return EventResponse.from(updateEvent);
    }

    @Transactional
    public EventResponse changeStatus(Long id, EventStatusRequest request) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

        if (!event.getStatus().canTransitionTo(request.status())) {
            throw new ConflictException("Cannot change status from " + event.getStatus() + " to " + request.status());
        }

        event.setStatus(request.status());

        return EventResponse.from(event);
    }

    private String trimmedOrNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isBlank() ? null : trimmed;
    }
}
