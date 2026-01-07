
CREATE TABLE IF NOT EXISTS assignments (
    id BIGSERIAL PRIMARY KEY,

    name VARCHAR(500) NOT NULL,

    description TEXT,

    assignment_type VARCHAR(50) NOT NULL,

    duration_minutes INTEGER DEFAULT 0,

    lesson_id BIGINT REFERENCES lessons(id),
    chapter_id BIGINT REFERENCES chapters(id),
    grade_id BIGINT REFERENCES grades(id),

    -- Access control
    scope VARCHAR(20) NOT NULL DEFAULT 'PUBLIC',
    owner_id UUID REFERENCES users(id),

    -- Timestamps
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT check_assignment_parent CHECK (
        (lesson_id IS NOT NULL AND chapter_id IS NULL AND grade_id IS NULL) OR
        (lesson_id IS NULL AND chapter_id IS NOT NULL AND grade_id IS NULL) OR
        (lesson_id IS NULL AND chapter_id IS NULL AND grade_id IS NOT NULL) OR
        (lesson_id IS NULL AND chapter_id IS NULL AND grade_id IS NULL)
    )
);

CREATE INDEX idx_assignments_public ON assignments(id) WHERE scope = 'PUBLIC';
CREATE INDEX idx_assignments_owner ON assignments(owner_id) WHERE scope = 'PRIVATE';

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
-- Insert sample data for assignments
INSERT INTO assignments (name, description, assignment_type, duration_minutes, lesson_id) VALUES
('Bài tập bài 6', 'Bài tập về nhà cho Bài 6: Các số 1, 2, 3', 'LESSON_PRACTICE', 0, 1);

INSERT INTO assignments (name, description, assignment_type, duration_minutes, lesson_id) VALUES
('Test', 'Bài tập về nhà cho Bài 6: Các số 1, 2, 3', 'LESSON_PRACTICE', 0, 1);

INSERT INTO assignments (name, description, assignment_type, duration_minutes, chapter_id) VALUES
('Bài kiểm tra chương 2', 'Các số đến 10', 'CHAPTER_TEST', 30, 2);

INSERT INTO assignments (name, description, assignment_type, duration_minutes, grade_id) VALUES
('Bài tập kiểm tra cuối kỳ 1', 'Bài tập kiểm tra cuối kỳ 1', 'GRADE_EXAM', 60, 1);

