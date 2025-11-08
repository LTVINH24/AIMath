-- Bảng khối lớp (Lớp 1, Lớp 2...)
CREATE TABLE grades (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT
);

-- Bảng chương học
CREATE TABLE chapters (
    id BIGSERIAL PRIMARY KEY,
    grade_id INT NOT NULL,
    title VARCHAR(255) NOT NULL,
    order_index INT DEFAULT 0, -- Thứ tự hiển thị của chương
    description TEXT,
    CONSTRAINT fk_grade
        FOREIGN KEY(grade_id)
        REFERENCES grades(id)
);

-- Bảng bài học
CREATE TABLE lessons (
    id BIGSERIAL PRIMARY KEY,
    chapter_id BIGINT NOT NULL,
    title VARCHAR(255) NOT NULL,
    order_index INT DEFAULT 0, -- Thứ tự bài học trong chương
    CONSTRAINT fk_chapter
        FOREIGN KEY(chapter_id)
        REFERENCES chapters(id)
        ON DELETE CASCADE
);

-- Bảng chi tiết nội dung bài học (video, slide, text)
CREATE TYPE lesson_content_type AS ENUM ('VIDEO', 'SLIDE', 'ARTICLE');

CREATE TABLE lesson_content (
    id BIGSERIAL PRIMARY KEY,
    lesson_id BIGINT NOT NULL,
    content_type lesson_content_type NOT NULL,
    title VARCHAR(255),
    content_url TEXT, -- Link video (Youtube, Vimeo) hoặc link slide (Google Slide)
    content_text TEXT, -- Nội dung bài viết/giải thích
    CONSTRAINT fk_lesson
        FOREIGN KEY(lesson_id)
        REFERENCES lessons(id)
        ON DELETE CASCADE
);
