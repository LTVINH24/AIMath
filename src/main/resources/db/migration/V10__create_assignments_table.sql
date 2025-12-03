
CREATE TABLE IF NOT EXISTS assignments (
    id BIGSERIAL PRIMARY KEY,

    name VARCHAR(500) NOT NULL,

    description TEXT,

    assignment_type VARCHAR(50) NOT NULL,

    duration_minutes INTEGER DEFAULT 0,

    lesson_id BIGINT REFERENCES lessons(id),
    chapter_id BIGINT REFERENCES chapters(id),
    grade_id BIGINT REFERENCES grades(id),

    -- Timestamps
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT check_assignment_parent CHECK (
        (lesson_id IS NOT NULL AND chapter_id IS NULL AND grade_id IS NULL) OR
        (lesson_id IS NULL AND chapter_id IS NOT NULL AND grade_id IS NULL) OR
        (lesson_id IS NULL AND chapter_id IS NULL AND grade_id IS NOT NULL)
    )
);

-- Trigger: auto-update updated_at
CREATE OR REPLACE FUNCTION update_updated_at_column()
    RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_assignments_updated_at
    BEFORE UPDATE ON assignments
    FOR EACH ROW
EXECUTE FUNCTION update_updated_at_column();

