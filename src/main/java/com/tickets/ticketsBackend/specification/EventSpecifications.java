package com.tickets.ticketsBackend.specification;

import com.tickets.ticketsBackend.entity.Event;
import com.tickets.ticketsBackend.entity.EventStatus;
import org.springframework.data.jpa.domain.Specification;

public final class EventSpecifications {
    private EventSpecifications() {
    }

    public static Specification<Event> hasStatus(EventStatus status) {
        return (root, query, cb) -> cb.equal(root.get("status"), status);
    }
    public static Specification<Event> hasCity(String city) {
        return (root, query, cb) ->
                cb.equal(cb.lower(root.get("city")), city.toLowerCase());
    }
}
