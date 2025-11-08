-- Loại câu hỏi (trắc nghiệm, điền khuyết)
CREATE TYPE question_type AS ENUM ('MULTIPLE_CHOICE', 'FILL_IN_BLANK');
-- Nguồn tạo câu hỏi (thủ công, AI)
CREATE TYPE question_source AS ENUM ('MANUAL', 'AI');

-- Bảng câu hỏi
CREATE TABLE questions (
    id BIGSERIAL PRIMARY KEY,
    lesson_id BIGINT, -- Câu hỏi thuộc bài học nào
    chapter_id BIGINT, -- Hoặc thuộc chương nào
    grade_id INT, -- Hoặc thuộc khối lớp nào
    content TEXT NOT NULL,
    question_type question_type NOT NULL,
    difficulty SMALLINT DEFAULT 1 CHECK (difficulty BETWEEN 1 AND 5),
    explanation TEXT, -- Giải thích chi tiết cho câu hỏi
    created_by question_source NOT NULL DEFAULT 'MANUAL',
    source_question_id BIGINT, -- Nếu sinh từ AI (tương tự câu nào)
    CONSTRAINT fk_lesson
        FOREIGN KEY(lesson_id)
        REFERENCES lessons(id)
        ON DELETE SET NULL,
    CONSTRAINT fk_chapter
        FOREIGN KEY(chapter_id)
        REFERENCES chapters(id)
        ON DELETE SET NULL,
    CONSTRAINT fk_grade
        FOREIGN KEY(grade_id)
        REFERENCES grades(id)
        ON DELETE SET NULL,
    CONSTRAINT fk_source_question
        FOREIGN KEY(source_question_id)
        REFERENCES questions(id)
        ON DELETE SET NULL
);

-- Bảng các lựa chọn trả lời (cho câu hỏi trắc nghiệm)
CREATE TABLE answer_options (
    id BIGSERIAL PRIMARY KEY,
    question_id BIGINT NOT NULL,
    option_text TEXT NOT NULL,
    is_correct BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT fk_question
        FOREIGN KEY(question_id)
        REFERENCES questions(id)
        ON DELETE CASCADE
);

-- Index
CREATE INDEX idx_questions_lesson ON questions(lesson_id);
CREATE INDEX idx_questions_chapter ON questions(chapter_id);
CREATE INDEX idx_answer_options_question ON answer_options(question_id);
