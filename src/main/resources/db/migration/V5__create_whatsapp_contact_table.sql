CREATE TABLE whatsapp_contact (
    id VARCHAR(36) PRIMARY KEY,
    session_id VARCHAR(36) NOT NULL REFERENCES session (id),
    name VARCHAR(150) NOT NULL,
    phone_number VARCHAR(20) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL
);

CREATE INDEX idx_whatsapp_contact_session_id ON whatsapp_contact (session_id);
