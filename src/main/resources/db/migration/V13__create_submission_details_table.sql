
CREATE TABLE IF NOT EXISTS submission_details (
    id BIGSERIAL PRIMARY KEY,
    submission_id BIGINT NOT NULL REFERENCES submissions(id),
    question_id BIGINT NOT NULL REFERENCES questions(id),
    selected_answer_id BIGINT REFERENCES question_answers(id),
    matching_answer_id BIGINT REFERENCES question_answers(id),
    blank_index INT,
    answer_text VARCHAR(500),
    points_earned DOUBLE PRECISION DEFAULT 0.0,
    is_correct BOOLEAN DEFAULT FALSE
);


