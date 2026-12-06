package com.tickets.ticketsBackend.repository;

import com.tickets.ticketsBackend.entity.EventCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<EventCategory, Long> {
    boolean existBynName(String name);
    boolean existBySlug(Long slug);
    Optional<EventCategory> findBySlug(String slug);
}
