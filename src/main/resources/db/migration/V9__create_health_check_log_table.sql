CREATE TABLE health_check_log (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(20) NOT NULL,
    details VARCHAR(500),
    checked_at TIMESTAMPTZ NOT NULL,
    created_at TIMESTAMPTZ NOT NULL
);

CREATE INDEX idx_health_check_log_checked_at ON health_check_log (checked_at DESC);
