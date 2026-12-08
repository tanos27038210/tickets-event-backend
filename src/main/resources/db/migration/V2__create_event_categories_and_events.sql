create table event_categories
(
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name       VARCHAR(255) NOT NULL UNIQUE,
    slug       VARCHAR(255) NOT NULL UNIQUE,
    created_at TIMESTAMP    NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP    NOT NULL DEFAULT NOW()
);

create table events
(
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    category_id     BIGINT       NOT NULL REFERENCES event_categories (id),
    created_by_id   BIGINT       NOT NULL REFERENCES users (id),
    title           VARCHAR(150) NOT NULL,
    description     TEXT,
    venue_name      VARCHAR(150),
    city            VARCHAR(100),
    address         VARCHAR(255),
    start_date_time TIMESTAMP    NOT NULL,
    end_date_time   TIMESTAMP    NOT NULL,
    image_url       VARCHAR(255),
    status          VARCHAR(20)  NOT NULL CHECK ( status in ('DRAFT', 'PUBLISHED', 'CANCELLED', 'COMPLETED')),
    created_at      TIMESTAMP    NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMP    NOT NULL DEFAULT NOW(),
    CONSTRAINT chk_event_start_date_time CHECK ( start_date_time < end_date_time )
);

CREATE INDEX idx_events_status_start ON events (status, start_date_time);
CREATE INDEX idx_events_category_id ON events (category_id);
CREATE INDEX idx_events_city ON events (city);