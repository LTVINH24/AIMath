-- Migration: V7__create_questions_table.sql
-- Description: Create questions table for organizing questions by questions

CREATE TABLE IF NOT EXISTS questions (
    id BIGSERIAL PRIMARY KEY,

    -- Relationship
    lesson_id BIGINT NOT NULL,

    -- Basic info
    question_type VARCHAR(20) NOT NULL,

    -- Metadata
    content TEXT NOT NULL,

    difficulty VARCHAR(20) NOT NULL DEFAULT 'EASY',

    explanation TEXT,
    -- Timestamps
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    -- Foreign key
    CONSTRAINT fk_questions_lessons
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

CREATE TRIGGER trg_questions_updated_at
    BEFORE UPDATE ON questions
    FOR EACH ROW
EXECUTE FUNCTION update_updated_at_column();

