package com.tickets.ticketsBackend.entity;

public enum EventStatus {
    DRAFT,
    PUBLISHED,
    CANCELLED,
    COMPLETED;

    public boolean canTransitionTo(EventStatus nextStatus) {
        if (nextStatus == null) {
            return false;
        }
        return switch (this) {
            case DRAFT -> nextStatus == PUBLISHED || nextStatus == CANCELLED;
            case PUBLISHED -> nextStatus == CANCELLED || nextStatus == COMPLETED;
            case CANCELLED, COMPLETED -> false;
        };
    }
}
