
CREATE TABLE IF NOT EXISTS assignment_questions (
    id BIGSERIAL PRIMARY KEY,

    assignment_id BIGINT NOT NULL REFERENCES assignments(id),
    question_id BIGINT NOT NULL REFERENCES questions(id),
    points DOUBLE PRECISION DEFAULT 1.0,
    display_order INTEGER,
    UNIQUE(assignment_id, question_id),
    -- Timestamps
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Trigger: auto-update updated_at
CREATE OR REPLACE FUNCTION update_updated_at_column()
    RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_assignment_questions_updated_at
    BEFORE UPDATE ON assignment_questions
    FOR EACH ROW
EXECUTE FUNCTION update_updated_at_column();
-- Insert sample data for assignment_questions
INSERT INTO assignment_questions (assignment_id, question_id, points, display_order) VALUES
(1, 1, 2.0, 1),
(1, 2, 2.0, 2),
(1, 3, 2.0, 3),
(1, 4, 2.0, 4),
(1, 5, 1.0, 5),
(1, 6, 1.0, 6),
(2, 1, 2.0, 1),
(3, 1, 2.0, 1),
(3, 2, 2.0, 2),
(3, 3, 2.0, 3),
(3, 4, 2.0, 4),
(3, 5, 1.0, 5),
(3, 6, 1.0, 6),
(4, 1, 2.0, 1),
(4, 2, 2.0, 2),
(4, 3, 2.0, 3),
(4, 4, 2.0, 4),
(4, 5, 1.0, 5),
(4, 6, 1.0, 6);




