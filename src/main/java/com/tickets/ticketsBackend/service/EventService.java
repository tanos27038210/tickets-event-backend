package com.tickets.ticketsBackend.service;

import com.tickets.ticketsBackend.dto.EventRequest;
import com.tickets.ticketsBackend.dto.EventResponse;
import com.tickets.ticketsBackend.entity.Event;
import com.tickets.ticketsBackend.exception.ResourceNotFoundException;
import com.tickets.ticketsBackend.repository.EventCategoryRepository;
import com.tickets.ticketsBackend.repository.EventRepository;
import com.tickets.ticketsBackend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class EventService {
    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final EventCategoryRepository eventCategoryRepository;

    public EventService(EventRepository eventRepository,
                        UserRepository userRepository,
                        EventCategoryRepository eventCategoryRepository) {
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
        this.eventCategoryRepository = eventCategoryRepository;
    }

    @Transactional
    public EventResponse createEvent(EventRequest request) {
        if (eventRepository.existsEventCategoryId(request.category().getId())) {
            throw new ResourceNotFoundException("Category not found");
        }

        if (eventRepository.existsCreatedById(request.createdBy().getId())) {
            throw new ResourceNotFoundException("User not found");
        }

        Event createEvent = new Event();
        createEvent.setCategory(request.category());
        createEvent.setCreatedBy(request.createdBy());
        createEvent.setTitle(request.title());
        createEvent.setDescription(request.description());
        createEvent.setVenueName(request.venueName());
        createEvent.setCity(request.city());
        createEvent.setAddress(request.address());
        createEvent.setStartDateTime(request.startDateTime());
        createEvent.setEndDateTime(request.endDateTime());
        createEvent.setStatus(request.status());

        Event saved = eventRepository.save(createEvent);

        return EventResponse.from(saved);

    }

    public List<EventResponse> getAllEvents() {
        return eventRepository.findAll()
                .stream()
                .map(EventResponse::from)
                .toList();
    }

    @Transactional
    public EventResponse updateEvent(Long id,
                                     EventRequest request) {
        Event updateEvent = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

        eventCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        updateEvent.setCategory(request.category());
        updateEvent.setCreatedBy(request.createdBy());
        updateEvent.setTitle(request.title());
        updateEvent.setDescription(request.description());
        updateEvent.setVenueName(request.venueName());
        updateEvent.setCity(request.city());
        updateEvent.setAddress(request.address());
        updateEvent.setStartDateTime(request.startDateTime());
        updateEvent.setEndDateTime(request.endDateTime());
        updateEvent.setStatus(request.status());

        return EventResponse.from(updateEvent);
    }

    @Transactional
    public void deleteEvent(Long id) {
        Event deleteEvent = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

        eventRepository.delete(deleteEvent);
    }
}
