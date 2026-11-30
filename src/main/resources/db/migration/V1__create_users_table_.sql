create table users
(
    id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    provider_id   VARCHAR(255),
    email         VARCHAR(100) UNIQUE                                              NOT NULL,
    password_hash VARCHAR(255),
    full_name     VARCHAR(150)                                                     NOT NULL,
    phone         VARCHAR(50),
    role          VARCHAR(20) CHECK ( role IN ('USER', 'ADMIN', 'EVENT_MANAGER') ) NOT NULL,
    status        VARCHAR(20) CHECK ( status IN ('ACTIVE', 'BLOCKED') )            NOT NULL,
    provider      VARCHAR(50),
    created_at    TIMESTAMP                                                        NOT NULL DEFAULT NOW(),
    updated_at    TIMESTAMP                                                        NOT NULL DEFAULT NOW()
)