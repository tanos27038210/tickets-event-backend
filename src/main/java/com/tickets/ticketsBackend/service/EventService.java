package com.tickets.ticketsBackend.service;

import com.tickets.ticketsBackend.dto.EventCreateRequest;
import com.tickets.ticketsBackend.dto.EventResponse;
import com.tickets.ticketsBackend.entity.Event;
import com.tickets.ticketsBackend.entity.EventCategory;
import com.tickets.ticketsBackend.entity.EventStatus;
import com.tickets.ticketsBackend.entity.User;
import com.tickets.ticketsBackend.exception.ResourceNotFoundException;
import com.tickets.ticketsBackend.repository.EventCategoryRepository;
import com.tickets.ticketsBackend.repository.EventRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class EventService {
    private final EventRepository eventRepository;
    private final EventCategoryRepository eventCategoryRepository;

    public EventService(EventRepository eventRepository,
                        EventCategoryRepository eventCategoryRepository) {
        this.eventRepository = eventRepository;
        this.eventCategoryRepository = eventCategoryRepository;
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
        create.setDescription(request.description().trim());
        create.setVenueName(request.venueName().trim());
        create.setCity(request.city().trim());
        create.setAddress(request.address().trim());
        create.setStartDateTime(request.startDateTime());
        create.setEndDateTime(request.endDateTime());
        create.setStatus(EventStatus.DRAFT);

        Event saved = eventRepository.save(create);

        return EventResponse.from(saved);
    }
//
//    public List<EventResponse> getAllEvents() {
//        return eventRepository.findAll()
//                .stream()
//                .map(EventResponse::from)
//                .toList();
//    }
//
//    @Transactional
//    public EventResponse updateEvent(Long id,
//                                     EventCreateRequest request) {
//        Event updateEvent = eventRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
//
//        eventCategoryRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
//
//        userRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
//
//        updateEvent.setCategory(request.category());
//        updateEvent.setCreatedBy(request.createdBy());
//        updateEvent.setTitle(request.title());
//        updateEvent.setDescription(request.description());
//        updateEvent.setVenueName(request.venueName());
//        updateEvent.setCity(request.city());
//        updateEvent.setAddress(request.address());
//        updateEvent.setStartDateTime(request.startDateTime());
//        updateEvent.setEndDateTime(request.endDateTime());
//        updateEvent.setStatus(request.status());
//
//        return EventResponse.from(updateEvent);
//    }
//
//    @Transactional
//    public void deleteEvent(Long id) {
//        Event deleteEvent = eventRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
//
//        eventRepository.delete(deleteEvent);
//    }
}
