-- Bảng bình luận (dưới bài học)
CREATE TABLE comments (
    id BIGSERIAL PRIMARY KEY,
    user_id UUID NOT NULL,
    lesson_id BIGINT NOT NULL,
    parent_comment_id BIGINT, -- Để trả lời bình luận
    content TEXT NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_lesson
        FOREIGN KEY(lesson_id)
        REFERENCES lessons(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_parent_comment
        FOREIGN KEY(parent_comment_id)
        REFERENCES comments(id)
        ON DELETE CASCADE
);

-- Bảng chủ đề diễn đàn
CREATE TABLE forum_threads (
    id BIGSERIAL PRIMARY KEY,
    user_id UUID NOT NULL,
    title VARCHAR(255) NOT NULL,
    content TEXT NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
        ON DELETE SET NULL
);

-- Bảng bài đăng trong diễn đàn (trả lời chủ đề)
CREATE TABLE forum_posts (
    id BIGSERIAL PRIMARY KEY,
    thread_id BIGINT NOT NULL,
    user_id UUID NOT NULL,
    parent_post_id BIGINT, -- Để trả lời bài đăng khác
    content TEXT NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_thread
        FOREIGN KEY(thread_id)
        REFERENCES forum_threads(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_parent_post
        FOREIGN KEY(parent_post_id)
        REFERENCES forum_posts(id)
        ON DELETE CASCADE
);
