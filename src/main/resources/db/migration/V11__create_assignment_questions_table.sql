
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

