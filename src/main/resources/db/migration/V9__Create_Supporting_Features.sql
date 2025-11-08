-- Bảng thông báo
CREATE TABLE notifications (
    id BIGSERIAL PRIMARY KEY,
    user_id UUID, -- NULL nếu là thông báo toàn hệ thống
    title VARCHAR(255) NOT NULL,
    message TEXT NOT NULL,
    link TEXT, -- Đường dẫn khi click vào
    is_read BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);

-- Bảng báo cáo lỗi/góp ý
CREATE TYPE bug_report_status AS ENUM ('OPEN', 'IN_PROGRESS', 'CLOSED');

CREATE TABLE bug_reports (
    id BIGSERIAL PRIMARY KEY,
    user_id UUID, -- User báo cáo
    description TEXT NOT NULL,
    page_url TEXT, -- URL trang bị lỗi
    status bug_report_status NOT NULL DEFAULT 'OPEN',
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    resolved_by_user_id UUID, -- Admin xử lý
    CONSTRAINT fk_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
        ON DELETE SET NULL,
    CONSTRAINT fk_admin
        FOREIGN KEY(resolved_by_user_id)
        REFERENCES users(id)
        ON DELETE SET NULL
);

-- Bảng danh sách thành tựu (Master list)
CREATE TABLE achievements (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    description TEXT NOT NULL,
    icon_url TEXT
);

-- Bảng thành tựu user đạt được
CREATE TABLE user_achievements (
    user_id UUID NOT NULL,
    achievement_id INT NOT NULL,
    earned_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (user_id, achievement_id),
    CONSTRAINT fk_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_achievement
        FOREIGN KEY(achievement_id)
        REFERENCES achievements(id)
        ON DELETE CASCADE
);
