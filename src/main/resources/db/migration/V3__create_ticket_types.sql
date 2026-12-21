create table ticket_types
(
    id                 BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    event_id           BIGINT         NOT NULL REFERENCES events (id),
    name               VARCHAR(100)   NOT NULL,
    description        VARCHAR(255),
    base_price         NUMERIC(12, 2) NOT NULL,
    total_quantity     INTEGER        NOT NULL,
    available_quantity INTEGER        NOT NULL,
    max_per_user       INTEGER        NOT NULL DEFAULT 10,
    active             BOOLEAN        NOT NULL DEFAULT TRUE,
    created_at         TIMESTAMP      NOT NULL DEFAULT NOW(),
    updated_at         TIMESTAMP      NOT NULL DEFAULT NOW(),

    CONSTRAINT chk_ticket_types_price CHECK (base_price >= 0),
    CONSTRAINT chk_ticket_types_total CHECK (total_quantity >= 0),
    CONSTRAINT chk_ticket_types_available CHECK (available_quantity >= 0 AND available_quantity <= total_quantity),
    CONSTRAINT chk_ticket_types_max_per_user CHECK (max_per_user > 0)
);

CREATE INDEX idx_ticket_types_event_id ON ticket_types (event_id);