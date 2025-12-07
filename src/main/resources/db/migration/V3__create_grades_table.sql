-- Migration: V3__create_grades_table.sql
-- Description: Create grades table for managing school grades (Lớp học)

CREATE TABLE IF NOT EXISTS grades (
    id BIGSERIAL PRIMARY KEY,

    -- Basic info
    name VARCHAR(50) NOT NULL,
    description TEXT,

    -- Display & Status
    display_order INT NOT NULL DEFAULT 0 CHECK (display_order >= 0),
    is_active BOOLEAN NOT NULL DEFAULT TRUE,

    -- Metadata
    icon_url VARCHAR(500),
    -- Timestamps
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Indexes
CREATE INDEX IF NOT EXISTS idx_display_order ON grades(display_order);
CREATE INDEX IF NOT EXISTS idx_is_active ON grades(is_active);

-- Sample data
INSERT INTO grades (name, description, display_order)
VALUES ('Lớp 1', 'Chương trình Toán lớp 1', 1);

INSERT INTO grades (name, description, display_order)
VALUES ('Lớp 2', 'Chương trình Toán lớp 2', 2);

INSERT INTO grades (name, description, display_order)
VALUES ('Lớp 3', 'Chương trình Toán lớp 3', 3);

INSERT INTO grades (name, description, display_order)
VALUES ('Lớp 4', 'Chương trình Toán lớp 4', 4);

INSERT INTO grades (name, description, display_order)
VALUES ('Lớp 5', 'Chương trình Toán lớp 5', 5);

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
