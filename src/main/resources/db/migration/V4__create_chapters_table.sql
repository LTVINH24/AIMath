-- Migration: V4__create_chapters_table.sql
-- Description: Create chapters table for organizing lessons by chapter

CREATE TABLE IF NOT EXISTS chapters (
    id BIGSERIAL PRIMARY KEY,

    -- Relationship
    grade_id BIGINT NOT NULL,

    semester VARCHAR(20) NOT NULL DEFAULT '1',
    -- Basic info
    name VARCHAR(255) NOT NULL,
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
INSERT INTO chapters (grade_id, name, description, display_order,estimated_hours) VALUES
(1, 'Chương 1: Làm quen với một số hình', 'Nhận biết số, đếm số từ 1 đến 10', 1, 1.5),
(1, 'Chương 2: Các số đến 10', 'Giới thiệu phép tính cơ bản trong phạm vi 10', 2, 2.0),
(1, 'Chương 3: Phép cộng, phép trừ trong phạm vi 10', 'Giới thiệu phép cộng, phép trừ cơ bản trong phạm vi 10', 3, 1.5),
(1, 'Chương 4: Các số đến 20', 'Giới thiệu các số và các phép tính trong giới hạn 20', 4, 2.0),
(1, 'Chương 5: Các số đến 100', 'Giới thiệu các số và các phép tính trong giới hạn 100', 5, 2.0);
