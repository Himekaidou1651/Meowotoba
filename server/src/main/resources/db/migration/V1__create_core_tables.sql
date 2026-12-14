CREATE TABLE IF NOT EXISTS users (
    id UUID PRIMARY KEY,
    email VARCHAR(320) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE IF NOT EXISTS learning_event (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL REFERENCES users(id),
    client_seq BIGINT NOT NULL,
    event_type VARCHAR(64) NOT NULL,
    card_id UUID NULL,
    skill_tag VARCHAR(128) NOT NULL,
    payload JSONB NOT NULL,
    occurred_at TIMESTAMPTZ NOT NULL,
    received_at TIMESTAMPTZ NOT NULL,
    UNIQUE (user_id, client_seq)
);

CREATE TABLE IF NOT EXISTS review_state (
    user_id UUID NOT NULL REFERENCES users(id),
    card_id UUID NOT NULL,
    interval_days INTEGER NOT NULL,
    ease_factor REAL NOT NULL,
    repetition INTEGER NOT NULL,
    next_review_at TIMESTAMPTZ NOT NULL,
    server_version BIGINT NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL,
    PRIMARY KEY (user_id, card_id)
);

CREATE TABLE IF NOT EXISTS daily_learning_summary (
    user_id UUID NOT NULL REFERENCES users(id),
    date DATE NOT NULL,
    xp INTEGER NOT NULL DEFAULT 0,
    minutes INTEGER NOT NULL DEFAULT 0,
    cards_completed INTEGER NOT NULL DEFAULT 0,
    new_cards INTEGER NOT NULL DEFAULT 0,
    review_cards INTEGER NOT NULL DEFAULT 0,
    accuracy REAL NOT NULL DEFAULT 0,
    skill_breakdown JSONB NOT NULL DEFAULT '{}'::jsonb,
    PRIMARY KEY (user_id, date)
);
