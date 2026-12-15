package com.tickets.ticketsBackend.specification;

import com.tickets.ticketsBackend.entity.Event;
import com.tickets.ticketsBackend.entity.EventStatus;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;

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

    public static Specification<Event> hasCategory(Long categoryId) {
        return (root, query, cb) -> cb.equal(root.get("category").get("id"), categoryId);
    }

    public static Specification<Event> startsFrom(LocalDateTime from) {
        return (root, query, cb) -> cb.greaterThanOrEqualTo(root.get("startDateTime"), from);
    }

    public static Specification<Event> startsTo(LocalDateTime to) {
        return (root,query, cb) -> cb.lessThanOrEqualTo(root.get("startDateTime"), to);
    }

    public static Specification<Event> matchesKeyword(String keyword) {
        return (root, query, cb) -> {
            String pattern = "%" + keyword.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("title")), pattern),
                    cb.like(cb.lower(root.get("description")), pattern),
                    cb.like(cb.lower(root.get("venueName")), pattern),
                    cb.like(cb.lower(root.get("city")), pattern)
            );
        };
    }

}
