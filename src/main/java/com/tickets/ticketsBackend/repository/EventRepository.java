package com.tickets.ticketsBackend.repository;

import com.tickets.ticketsBackend.entity.Event;
import com.tickets.ticketsBackend.entity.EventStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface EventRepository extends JpaRepository<Event, Long>, JpaSpecificationExecutor<Event> {
    boolean existsByCategoryId(Long categoryId);
    Page<Event> findByStatus(EventStatus status, Pageable pageable);
}
