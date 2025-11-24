-- Migration: V3__create_grades_table.sql
-- Description: Create grades table for managing school grades (Lớp học)

CREATE TABLE IF NOT EXISTS grades (
    id BIGSERIAL PRIMARY KEY,

    -- Basic info
    name VARCHAR(50) NOT NULL,
    code VARCHAR(20) NOT NULL UNIQUE,
    description TEXT,

    -- Display & Status
    display_order INT NOT NULL DEFAULT 0 CHECK (display_order >= 0),
    is_active BOOLEAN NOT NULL DEFAULT TRUE,

    -- Metadata
    icon_url VARCHAR(500),
    color_code VARCHAR(10),

    -- Timestamps
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Indexes
CREATE INDEX IF NOT EXISTS idx_code ON grades(code);
CREATE INDEX IF NOT EXISTS idx_display_order ON grades(display_order);
CREATE INDEX IF NOT EXISTS idx_is_active ON grades(is_active);

-- Sample data
INSERT INTO grades (name, code, description, display_order)
VALUES ('Lớp 1', 'GRADE_1', 'Chương trình Toán lớp 1', 1);

-- Trigger function for auto updating updated_at
CREATE OR REPLACE FUNCTION update_grades_updated_at()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- Trigger
CREATE TRIGGER trg_update_grades_updated_at
    BEFORE UPDATE ON grades
    FOR EACH ROW
    EXECUTE FUNCTION update_grades_updated_at();
