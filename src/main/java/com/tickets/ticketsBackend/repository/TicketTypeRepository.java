package com.tickets.ticketsBackend.repository;

import com.tickets.ticketsBackend.entity.TicketType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketTypeRepository extends JpaRepository<TicketType, Long> {
    List<TicketType> findByEventId(Long eventId);
    List<TicketType> findByEventIdAndActiveTrue(Long eventId);
}
