-- Trạng thái tiến độ học
CREATE TYPE progress_status AS ENUM ('NOT_STARTED', 'IN_PROGRESS', 'COMPLETED');

-- Bảng theo dõi tiến độ bài học của user
CREATE TABLE user_progress (
    id BIGSERIAL PRIMARY KEY,
    user_id UUID NOT NULL,
    lesson_id BIGINT NOT NULL,
    status progress_status NOT NULL DEFAULT 'NOT_STARTED',
    completed_at TIMESTAMP WITH TIME ZONE,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_lesson
        FOREIGN KEY(lesson_id)
        REFERENCES lessons(id)
        ON DELETE CASCADE,
    UNIQUE(user_id, lesson_id) -- Mỗi user chỉ có 1 progress cho 1 bài học
);

-- Bảng lưu các lần làm bài (bài tập hoặc bài kiểm tra)
CREATE TABLE user_exercise_attempts (
    id BIGSERIAL PRIMARY KEY,
    user_id UUID NOT NULL,
    lesson_id BIGINT, -- Lần làm bài tập của bài học
    test_id BIGINT, -- Lần làm bài kiểm tra
    start_time TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    end_time TIMESTAMP WITH TIME ZONE,
    score FLOAT, -- Điểm số (ví dụ: 8.5)
    CONSTRAINT fk_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_lesson
        FOREIGN KEY(lesson_id)
        REFERENCES lessons(id)
        ON DELETE SET NULL,
    CONSTRAINT fk_test
        FOREIGN KEY(test_id)
        REFERENCES tests(id)
        ON DELETE SET NULL,
    -- Đảm bảo mỗi lần làm chỉ thuộc 1 bài học hoặc 1 bài kiểm tra
    CONSTRAINT chk_attempt_source
        CHECK ((lesson_id IS NOT NULL AND test_id IS NULL) OR
               (lesson_id IS NULL AND test_id IS NOT NULL))
);

-- Bảng lưu chi tiết câu trả lời của user cho mỗi lần làm bài
CREATE TABLE user_answers (
    id BIGSERIAL PRIMARY KEY,
    attempt_id BIGINT NOT NULL,
    question_id BIGINT NOT NULL,
    selected_option_id BIGINT, -- Nếu là trắc nghiệm
    answer_text TEXT, -- Nếu là điền khuyết
    is_correct BOOLEAN,
    CONSTRAINT fk_attempt
        FOREIGN KEY(attempt_id)
        REFERENCES user_exercise_attempts(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_question
        FOREIGN KEY(question_id)
        REFERENCES questions(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_selected_option
        FOREIGN KEY(selected_option_id)
        REFERENCES answer_options(id)
        ON DELETE SET NULL
);
