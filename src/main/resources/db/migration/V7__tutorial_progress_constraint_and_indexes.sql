CREATE UNIQUE INDEX uq_tutorial_progress_active ON tutorial_progress (session_id, tutorial_id)
    WHERE status = 'IN_PROGRESS';

DROP INDEX IF EXISTS idx_history_entry_session_id;
CREATE INDEX idx_history_entry_session_occurred_at ON history_entry (session_id, occurred_at DESC);

DROP INDEX IF EXISTS idx_whatsapp_contact_session_id;
CREATE INDEX idx_whatsapp_contact_session_name ON whatsapp_contact (session_id, name);
