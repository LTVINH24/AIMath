-- Bảng lịch học
CREATE TABLE study_schedules (
    id BIGSERIAL PRIMARY KEY,
    user_id UUID NOT NULL,
    title VARCHAR(255) NOT NULL,
    start_time TIMESTAMP WITH TIME ZONE NOT NULL,
    end_time TIMESTAMP WITH TIME ZONE NOT NULL,
    reminder_sent BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT fk_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);

-- Index để query lịch
CREATE INDEX idx_study_schedules_user_start_time ON study_schedules(user_id, start_time);

-- Bảng xếp hạng (có thể được cập nhật bằng 1 job)
CREATE TYPE leaderboard_period AS ENUM ('WEEKLY', 'MONTHLY', 'ALL_TIME');

CREATE TABLE leaderboard_scores (
    id BIGSERIAL PRIMARY KEY,
    user_id UUID NOT NULL,
    score INT NOT NULL DEFAULT 0,
    period_type leaderboard_period NOT NULL,
    period_start_date DATE NOT NULL,
    CONSTRAINT fk_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,
    UNIQUE(user_id, period_type, period_start_date) -- Đảm bảo duy nhất
);
