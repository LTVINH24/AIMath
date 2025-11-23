-- Migration: V3__create_grades_table.sql
-- Description: Create grades table for managing school grades (Lớp học)

CREATE TABLE IF NOT EXISTS grades (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    -- Basic info
    name VARCHAR(50) NOT NULL,  -- "Lớp 1", "Lớp 2", "Lớp 3"
    code VARCHAR(20) UNIQUE,    -- "GRADE_1", "GRADE_2", "GRADE_3"
    description TEXT,

    -- Display & Status
    display_order INT NOT NULL DEFAULT 0,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,

    -- Metadata
    icon_url VARCHAR(500),
    color_code VARCHAR(10),  -- For UI theming: "#FF5733"

-- Timestamps
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    -- Indexes
    INDEX idx_code (code),
    INDEX idx_display_order (display_order),
    INDEX idx_is_active (is_active)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insert sample data
INSERT INTO grades (name, code, description, display_order) VALUES
('Lớp 1', 'GRADE_1', 'Chương trình Toán lớp 1', 1);