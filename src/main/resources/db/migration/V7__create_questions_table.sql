-- Migration: V7__create_questions_table.sql
-- Description: Create questions table for organizing questions by questions

CREATE TABLE IF NOT EXISTS questions (
    id BIGSERIAL PRIMARY KEY,

    -- Relationship
    lesson_id BIGINT ,
    -- Access control
    scope VARCHAR(20) NOT NULL DEFAULT 'PUBLIC',
    owner_id UUID REFERENCES users(id),

    -- Basic info
    question_type VARCHAR(20) NOT NULL,

    -- Metadata
    content TEXT NOT NULL,

    content_url VARCHAR(500),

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

CREATE INDEX idx_questions_public ON questions(id) WHERE scope = 'PUBLIC';
CREATE INDEX idx_questions_owner ON questions(owner_id) WHERE scope = 'PRIVATE';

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
-- Insert sample data for questions
INSERT INTO questions (lesson_id, question_type, content, difficulty, explanation) VALUES
(1, 'SINGLE_CHOICE', 'Hãy chọn đáp án đúng 1 + 1 = ?', 'EASY', '1 + 1 = 2'),
(1, 'SINGLE_CHOICE', 'Hãy chọn đáp án đúng 1 + 2 = ?', 'EASY', '1 + 2 = 4'),
(1, 'MULTIPLE_CHOICE', 'Chọn tất cả các số nhỏ hơn 3', 'MEDIUM', 'Các số nhỏ hơn 3 là 0, 1, 2'),
(1, 'SINGLE_CHOICE', 'Hãy chọn đáp án đúng 3 - 2 = ?', 'EASY', '3 - 2 = 1'),
(1, 'FILL_BLANK', 'Mỗi bàn tay có 1 kẹo mút.\\nVậy 2 bàn tay có _ + _ = 2 kẹo mút.', 'EASY', '1 + 1 = 2'),
(1,'MATCHING','Hãy nối phép tính với đán áp đúng','EASY','Nối đúng đán áp với phép tính tương ứng');

