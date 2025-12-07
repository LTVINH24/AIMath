-- Migration: V8__create_fill_blank_answers_table.sql
-- Description: Create fill_blank_answers table for organizing fill_blank_answers answers by fill_blank_answers

CREATE TABLE IF NOT EXISTS fill_blank_answers (
    id BIGSERIAL PRIMARY KEY,

    -- Relationship
    question_id BIGINT NOT NULL,

    blank_index INT NOT NULL,

    answer_text  varchar(500) NOT NULL,
    -- Timestamps
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    -- Foreign key
    CONSTRAINT fk_fill_blank_answers_questions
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

CREATE TRIGGER trg_fill_blank_answers_updated_at
    BEFORE UPDATE ON fill_blank_answers
    FOR EACH ROW
EXECUTE FUNCTION update_updated_at_column();
-- Insert sample data for fill_blank_answers
INSERT INTO fill_blank_answers (question_id, blank_index, answer_text) VALUES
(5, 1, '1'),
(5, 2, '1');

