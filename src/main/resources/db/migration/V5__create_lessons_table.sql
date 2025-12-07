-- Migration: V4__create_chapters_table.sql
-- Description: Create chapters table for organizing lessons by chapter

CREATE TABLE IF NOT EXISTS lessons (
    id BIGSERIAL PRIMARY KEY,

    -- Relationship
    chapter_id BIGINT NOT NULL,

    -- Basic info
    name VARCHAR(255) NOT NULL,
    description TEXT,

    -- Display & Status
    display_order INT NOT NULL DEFAULT 0,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,

    -- Metadata
    thumbnail_url VARCHAR(500),

    -- Timestamps
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    -- Foreign key
    CONSTRAINT fk_chapter_grade
        FOREIGN KEY (chapter_id) REFERENCES chapters(id)
            ON DELETE CASCADE
);

-- Indexes
CREATE INDEX idx_lessons_chapter_id ON lessons (chapter_id);
CREATE INDEX idx_lessons_display_order ON lessons (display_order);
CREATE INDEX idx_lessons_is_active ON lessons (is_active);

-- Trigger: auto-update updated_at
CREATE OR REPLACE FUNCTION update_updated_at_column()
    RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_lessons_updated_at
    BEFORE UPDATE ON lessons
    FOR EACH ROW
EXECUTE FUNCTION update_updated_at_column();

-- Insert sample data for Grade 1
INSERT INTO lessons (chapter_id, name, description, display_order) VALUES
(2, 'Bài 6: Các số 1, 2, 3', 'Nhận biết số, đếm số từ 1 đến 3', 1),
(2, 'Bài 7: Các số 4, 5', 'Nhận biết số, đếm số từ 1 đến 3', 2),
(2, 'Bài 8: Tách - Gộp số', 'Tách gộp số', 3),
(2, 'Bài 9: Bằng nhau, nhiều hơn, ít hơn', 'Bằng nhau, nhiều hơn, ít hơn', 4),
(2, 'Bài 10: So sánh các số: bằng, lớn hơn, bé hơn', 'So sánh các số: bằng, lớn hơn, bé hơn', 5),
(2, 'Bài 11: Các dấu =, >, <', 'Các dấu =, >, <', 6);