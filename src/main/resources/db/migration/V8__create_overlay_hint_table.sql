CREATE TABLE overlay_hint (
    id VARCHAR(36) PRIMARY KEY,
    session_id VARCHAR(36) NOT NULL REFERENCES session (id),
    label VARCHAR(150) NOT NULL,
    instruction VARCHAR(500) NOT NULL,
    target_description VARCHAR(500),
    x_position DOUBLE PRECISION NOT NULL,
    y_position DOUBLE PRECISION NOT NULL,
    width DOUBLE PRECISION NOT NULL,
    height DOUBLE PRECISION NOT NULL,
    created_at TIMESTAMPTZ NOT NULL
);

CREATE INDEX idx_overlay_hint_session_id ON overlay_hint (session_id);
