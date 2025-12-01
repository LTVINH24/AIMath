-- Migration: V8__create_question_answers_table.sql
-- Description: Create question_answers table for organizing questions answers by answers

CREATE TABLE IF NOT EXISTS question_answers (
    id BIGSERIAL PRIMARY KEY,

    -- Relationship
    question_id BIGINT NOT NULL,

    -- Metadata
    content TEXT NOT NULL,

    is_correct BOOLEAN DEFAULT FALSE,

    match_key VARCHAR(100) ,

    display_order INT NOT NULL DEFAULT 0,

    -- Timestamps
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    -- Foreign key
    CONSTRAINT fk_question_answers_questions
        FOREIGN KEY (question_id) REFERENCES questions(id)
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

CREATE TRIGGER trg_question_answers_updated_at
    BEFORE UPDATE ON question_answers
    FOR EACH ROW
EXECUTE FUNCTION update_updated_at_column();

