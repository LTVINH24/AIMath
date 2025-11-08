-- Bảng bài kiểm tra
CREATE TABLE tests (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    chapter_id BIGINT,
    grade_id INT,
    duration_minutes INT NOT NULL, -- Thời gian làm bài
    created_by question_source NOT NULL DEFAULT 'MANUAL',
    CONSTRAINT fk_chapter
        FOREIGN KEY(chapter_id)
        REFERENCES chapters(id)
        ON DELETE SET NULL,
    CONSTRAINT fk_grade
        FOREIGN KEY(grade_id)
        REFERENCES grades(id)
        ON DELETE SET NULL
);

-- Bảng trung gian câu hỏi - bài kiểm tra (Many-to-Many)
CREATE TABLE test_questions (
    test_id BIGINT NOT NULL,
    question_id BIGINT NOT NULL,
    PRIMARY KEY (test_id, question_id),
    CONSTRAINT fk_test
        FOREIGN KEY(test_id)
        REFERENCES tests(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_question
        FOREIGN KEY(question_id)
        REFERENCES questions(id)
        ON DELETE CASCADE
);
