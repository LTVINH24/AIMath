-- Migration: V4__create_chapters_table.sql
-- Description: Create chapters table for organizing lessons by chapter

CREATE TABLE IF NOT EXISTS chapters (
    id BIGSERIAL PRIMARY KEY,

    -- Relationship
    grade_id BIGINT NOT NULL,

    -- Basic info
    name VARCHAR(255) NOT NULL,
    code VARCHAR(50),
    description TEXT,

    -- Display & Status
    display_order INT NOT NULL DEFAULT 0,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,

    -- Metadata
    thumbnail_url VARCHAR(500),
    estimated_hours NUMERIC(5,2),    -- Estimated study hours

    -- Timestamps
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    -- Foreign key
    CONSTRAINT fk_chapter_grade
        FOREIGN KEY (grade_id) REFERENCES grades(id)
            ON DELETE CASCADE
);

-- Indexes
CREATE INDEX idx_chapters_grade_id ON chapters (grade_id);
CREATE INDEX idx_chapters_code ON chapters (code);
CREATE INDEX idx_chapters_display_order ON chapters (display_order);
CREATE INDEX idx_chapters_is_active ON chapters (is_active);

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
INSERT INTO chapters (grade_id, name, code, description, display_order) VALUES
(1, 'Chương 1: Làm quen với các số', 'G1_C1', 'Nhận biết số, đếm số từ 1 đến 10', 1),
(1, 'Chương 2: Phép cộng', 'G1_C2', 'Giới thiệu phép cộng cơ bản trong phạm vi 10', 2),
(1, 'Chương 3: Phép trừ', 'G1_C3', 'Giới thiệu phép trừ cơ bản trong phạm vi 10', 3);
