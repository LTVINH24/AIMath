
CREATE TABLE IF NOT EXISTS submission_details (
    id BIGSERIAL PRIMARY KEY,
    submission_id BIGINT NOT NULL REFERENCES submissions(id),
    question_id BIGINT NOT NULL REFERENCES questions(id),
    selectedAnswerId BIGINT REFERENCES question_answers(id),
    matchingAnswerId BIGINT REFERENCES question_answers(id),
    blankIndex INT,
    answerText VARCHAR(500),
    points_earned DOUBLE DEFAULT 0.0,
    is_correct BOOLEAN DEFAULT FALSE
);


-- Trigger: auto-update updated_at
CREATE OR REPLACE FUNCTION update_updated_at_column()
    RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_submission_details_updated_at
    BEFORE UPDATE ON submission_details
    FOR EACH ROW
EXECUTE FUNCTION update_updated_at_column();

