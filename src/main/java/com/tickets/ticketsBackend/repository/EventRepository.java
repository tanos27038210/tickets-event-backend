package com.tickets.ticketsBackend.repository;

import com.tickets.ticketsBackend.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
    boolean existsEventCategoryId(Long id);

    boolean existsCreatedById(Long id);
}
