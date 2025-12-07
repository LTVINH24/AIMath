
CREATE TABLE IF NOT EXISTS submission_details (
    id BIGSERIAL PRIMARY KEY,
    submitted_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Trigger: auto-update updated_at
CREATE OR REPLACE FUNCTION update_updated_at_column()
    RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_submission_details_updated_at
    BEFORE UPDATE ON submission_details
    FOR EACH ROW
EXECUTE FUNCTION update_updated_at_column();

