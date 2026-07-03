CREATE TABLE tutorial (
    id VARCHAR(36) PRIMARY KEY,
    code VARCHAR(100) NOT NULL UNIQUE,
    title VARCHAR(150) NOT NULL,
    description VARCHAR(500),
    created_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE tutorial_step (
    id VARCHAR(36) PRIMARY KEY,
    tutorial_id VARCHAR(36) NOT NULL REFERENCES tutorial (id),
    step_order INT NOT NULL,
    instruction VARCHAR(500) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    CONSTRAINT uq_tutorial_step_order UNIQUE (tutorial_id, step_order)
);

CREATE TABLE tutorial_progress (
    id VARCHAR(36) PRIMARY KEY,
    session_id VARCHAR(36) NOT NULL REFERENCES session (id),
    tutorial_id VARCHAR(36) NOT NULL REFERENCES tutorial (id),
    current_step_order INT NOT NULL,
    status VARCHAR(20) NOT NULL,
    started_at TIMESTAMPTZ NOT NULL,
    finished_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL
);

CREATE INDEX idx_tutorial_progress_session_id ON tutorial_progress (session_id);
CREATE INDEX idx_tutorial_step_tutorial_id ON tutorial_step (tutorial_id);
