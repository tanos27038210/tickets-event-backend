package com.tickets.ticketsBackend.service;

import com.tickets.ticketsBackend.dto.EventCategoryRequest;
import com.tickets.ticketsBackend.dto.EventCategoryResponse;
import com.tickets.ticketsBackend.entity.EventCategory;
import com.tickets.ticketsBackend.exception.ConflictException;
import com.tickets.ticketsBackend.exception.ResourceNotFoundException;
import com.tickets.ticketsBackend.repository.EventCategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class EventCategoryService {
    private final EventCategoryRepository eventCategoryRepository;

    public EventCategoryService(EventCategoryRepository eventCategoryRepository) {
        this.eventCategoryRepository = eventCategoryRepository;
    }

    @Transactional
    public EventCategoryResponse createEventCategory(EventCategoryRequest request) {
        EventCategoryRequest normalized = normalize(request);

        if (eventCategoryRepository.existsBySlug(normalized.slug())) {
            throw new ConflictException("Category slug already exists");
        }
        if (eventCategoryRepository.existsByNameIgnoreCase(normalized.name())) {
            throw new ConflictException("Category name already exists");
        }

        EventCategory category = new EventCategory();
        category.setName(normalized.name());
        category.setSlug(normalized.slug());

        EventCategory saved = eventCategoryRepository.save(category);

        return EventCategoryResponse.from(saved);
    }

    public List<EventCategoryResponse> getAllEventCategories() {
        return eventCategoryRepository.findAll()
                .stream()
                .map(EventCategoryResponse::from)
                .toList();
    }

    @Transactional
    public EventCategoryResponse updateEventCategory(Long id,
                                                     EventCategoryRequest request) {
        EventCategory updateCategory = eventCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        EventCategoryRequest normalized = normalize(request);

        if (eventCategoryRepository.existsBySlugAndIdNot(normalized.slug(), id)) {
            throw new ConflictException("Category slug already exists");
        }
        if (eventCategoryRepository.existsByNameIgnoreCaseAndIdNot(normalized.name(), id)) {
            throw new ConflictException("Category name already exists");
        }

        updateCategory.setName(normalized.name());
        updateCategory.setSlug(normalized.slug());

        return EventCategoryResponse.from(updateCategory);
    }

    @Transactional
    public void deleteEventCategory(Long id) {
        EventCategory deleteCategory = eventCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        eventCategoryRepository.delete(deleteCategory);
    }

    private EventCategoryRequest normalize(EventCategoryRequest request) {
        return new EventCategoryRequest(
                request.name().trim(),
                request.slug().trim().toLowerCase()
        );
    }
}
