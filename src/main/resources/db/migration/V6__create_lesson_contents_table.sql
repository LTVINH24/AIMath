-- Migration: V5__create_lesson_contents_table.sql
-- Description: Create lesson_contents table for organizing lesson_contents by lesson_contents

CREATE TABLE IF NOT EXISTS lesson_contents (
    id BIGSERIAL PRIMARY KEY,

    -- Relationship
    lesson_id BIGINT NOT NULL,

    -- Basic info
    content_type VARCHAR(20) NOT NULL,

    -- Metadata
    content_url VARCHAR(500),

    -- Timestamps
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    -- Foreign key
    CONSTRAINT fk_lesson_contents_lessons
        FOREIGN KEY (lesson_id) REFERENCES lessons(id)
            ON DELETE CASCADE
);

-- Trigger: auto-update updated_at
CREATE OR REPLACE FUNCTION update_updated_at_column()
    RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_lesson_contents_updated_at
    BEFORE UPDATE ON lesson_contents
    FOR EACH ROW
EXECUTE FUNCTION update_updated_at_column();
-- Insert sample data for lessons
INSERT INTO lesson_contents (lesson_id, content_type, content_url) VALUES
(1, 'VIDEO', 'https://www.youtube.com/watch?v=MqMSLydhvkA&list=PLPUZuj69QZufdf4NvUAalcveRV_dNjTOQ&index=4'),
(1, 'SLIDE', 'https://aimaths.fitbiz.io.vn/pdfs/1_6.pdf'),
(2, 'VIDEO', 'https://www.youtube.com/watch?v=hnaYxHEgcXo&list=PLPUZuj69QZufdf4NvUAalcveRV_dNjTOQ&index=5'),
(2, 'SLIDE', 'https://aimaths.fitbiz.io.vn/pdfs/1_7.pdf'),
(3, 'VIDEO', 'https://www.youtube.com/watch?v=Vk-4hm3Toq4&list=PLPUZuj69QZufdf4NvUAalcveRV_dNjTOQ&index=5&pp=iAQB'),
(3, 'SLIDE', 'https://aimaths.fitbiz.io.vn/pdfs/1_8.pdf'),
(4, 'VIDEO', 'https://www.youtube.com/watch?v=_t7rRVJRqUA&list=PLPUZuj69QZufdf4NvUAalcveRV_dNjTOQ&index=6&pp=iAQB'),
(4, 'SLIDE', 'https://aimaths.fitbiz.io.vn/pdfs/1_9.pdf'),
(5, 'VIDEO', 'https://www.youtube.com/watch?v=_t7rRVJRqUA&list=PLPUZuj69QZufdf4NvUAalcveRV_dNjTOQ&index=6&pp=iAQB'),
(5, 'SLIDE', 'https://aimaths.fitbiz.io.vn/pdfs/1_10.pdf'),
(6, 'VIDEO', 'youtube.com/watch?v=njnYV9eAqE8&list=PLPUZuj69QZufdf4NvUAalcveRV_dNjTOQ&index=7&pp=iAQB'),
(6, 'SLIDE', 'https://aimaths.fitbiz.io.vn/pdfs/1_11.pdf');

