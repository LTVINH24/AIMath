-- Migration: V8__create_question_answers_table.sql
-- Description: Create question_answers table for organizing questions answers by answers

CREATE TABLE IF NOT EXISTS question_answers (
    id BIGSERIAL PRIMARY KEY,

    -- Relationship
    question_id BIGINT NOT NULL,

    -- Metadata
    content TEXT NOT NULL,

    content_url VARCHAR(500),

    is_correct BOOLEAN DEFAULT FALSE,

    matching_column VARCHAR(20),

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
-- Insert sample data for question_answers
INSERT INTO question_answers (question_id, content, is_correct , display_order) VALUES
(1, '1', FALSE, 1),
(1, '2', TRUE, 2),
(1, '3', FALSE, 3),
(1, '4', FALSE, 4),
(2, '2', FALSE, 1),
(2, '3', TRUE, 2),
(2, '4', FALSE, 3),
(2, '5', FALSE, 4),
(3, '0', TRUE, 1),
(3, '1', TRUE, 2),
(3, '2', TRUE, 3),
(3, '3', FALSE, 4),
(3, '4', FALSE, 5),
(4, '1', TRUE, 1),
(4, '2', FALSE, 2),
(4, '3', FALSE, 3),
(4, '4', FALSE, 4);
INSERT INTO question_answers (question_id, content, is_correct, match_key , matching_column, display_order) VALUES
(6, '1 + 1', TRUE,'61','LEFT',1),
(6, '2', FALSE,'61','RIGHT',4),
(6, '2 + 1', TRUE,'62','LEFT',2),
(6, '3', FALSE,'62','RIGHT',3),
(6, '3 + 1', TRUE,'63','LEFT',3),
(6, '4', FALSE,'63','RIGHT',2),
(6, '4 - 1', TRUE,'64','LEFT',4),
(6, '3', FALSE,'64','RIGHT',1);


