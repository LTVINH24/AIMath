-- Bảng các Model AI
CREATE TABLE ai_models (
    id SERIAL PRIMARY KEY,
    model_name VARCHAR(255) NOT NULL UNIQUE,
    api_endpoint TEXT,
    is_active BOOLEAN NOT NULL DEFAULT TRUE
);

-- Loại người gửi tin nhắn
CREATE TYPE chat_sender AS ENUM ('USER', 'AI');

-- Bảng phiên chat (để nhóm các tin nhắn)
CREATE TABLE chat_sessions (
    id BIGSERIAL PRIMARY KEY,
    user_id UUID NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);

-- Bảng tin nhắn chat
CREATE TABLE chat_messages (
    id BIGSERIAL PRIMARY KEY,
    session_id BIGINT NOT NULL,
    sender chat_sender NOT NULL,
    message TEXT NOT NULL,
    timestamp TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_session
        FOREIGN KEY(session_id)
        REFERENCES chat_sessions(id)
        ON DELETE CASCADE
);

-- Bảng Mindmap
CREATE TABLE mindmaps (
    id BIGSERIAL PRIMARY KEY,
    user_id UUID NOT NULL,
    lesson_id BIGINT,
    chapter_id BIGINT,
    map_data JSONB, -- Lưu cấu trúc mindmap dưới dạng JSON
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_lesson
        FOREIGN KEY(lesson_id)
        REFERENCES lessons(id)
        ON DELETE SET NULL,
    CONSTRAINT fk_chapter
        FOREIGN KEY(chapter_id)
        REFERENCES chapters(id)
        ON DELETE SET NULL
);

-- Bảng lộ trình học (lưu dưới dạng JSON)
CREATE TABLE learning_paths (
    id BIGSERIAL PRIMARY KEY,
    user_id UUID NOT NULL UNIQUE,
    path_data JSONB, -- Cấu trúc lộ trình cá nhân hóa
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);
