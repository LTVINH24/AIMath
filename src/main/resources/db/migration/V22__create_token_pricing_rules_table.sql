
CREATE TABLE IF NOT EXISTS token_pricing_rules (
    id BIGSERIAL PRIMARY KEY,
    feature_name VARCHAR(100) NOT NULL,
    ai_model_id BIGSERIAL REFERENCES ai_models(id) ON DELETE SET NULL,
    token_cost INTEGER NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO token_pricing_rules (feature_name, ai_model_id, token_cost) VALUES
('CHAT', 1, 1),
('CHAT', 2, 1),
('CHAT', 3, 1),
('CHAT', 4, 1),
('CHAT', 5, 1),
('CHAT', 6, 1),
('GENERATION', 1, 1),
('GENERATION', 2, 1),
('GENERATION', 3, 1),
('GENERATION', 4, 1),
('GENERATION', 5, 1),
('GENERATION', 6, 1);