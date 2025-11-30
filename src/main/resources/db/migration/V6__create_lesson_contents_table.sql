-- Migration: V5__create_lesson_contents_table.sql
-- Description: Create lesson_contents table for organizing lesson_contents by lesson_contents

CREATE TABLE IF NOT EXISTS lesson_contents (
    id BIGSERIAL PRIMARY KEY,

    -- Relationship
    lesson_id BIGINT NOT NULL,

    -- Basic info
    content_type VARCHAR(20) NOT NULL,

    -- Metadata
    content_url VARCHAR(500),

    -- Timestamps
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    -- Foreign key
    CONSTRAINT fk_lesson_contents_lessons
        FOREIGN KEY (lesson_id) REFERENCES lessons(id)
            ON DELETE CASCADE
);

-- Trigger: auto-update updated_at
CREATE OR REPLACE FUNCTION update_updated_at_column()
    RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_lesson_contents_updated_at
    BEFORE UPDATE ON lesson_contents
    FOR EACH ROW
EXECUTE FUNCTION update_updated_at_column();

