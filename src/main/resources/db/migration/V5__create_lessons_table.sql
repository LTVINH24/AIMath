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
CREATE INDEX idx_lessons_chapter_id ON chapters (chapter_id);
CREATE INDEX idx_lessons_display_order ON chapters (display_order);
CREATE INDEX idx_lessons_is_active ON chapters (is_active);

-- Trigger: auto-update updated_at
CREATE OR REPLACE FUNCTION update_updated_at_column()
    RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_chapters_updated_at
    BEFORE UPDATE ON chapters
    FOR EACH ROW
EXECUTE FUNCTION update_updated_at_column();

-- Insert sample data for Grade 1
INSERT INTO chapters (chapter_id, name, description, display_order) VALUES
(1, 'Bài 1: Làm quen với các số', 'Nhận biết số, đếm số từ 1 đến 10', 1)