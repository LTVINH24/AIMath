
CREATE TABLE IF NOT EXISTS ai_models (
    id BIGSERIAL PRIMARY KEY,
    model_key VARCHAR(50) NOT NULL UNIQUE,
    model_name VARCHAR(100) NOT NULL,
    provider VARCHAR(100) ,
    description TEXT,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO ai_models (model_key, model_name, provider, description, is_active) VALUES
('GEMINI_2_0_FLASH', 'Gemini 2.0 Flash', 'Google', 'A powerful language model suitable for a wide range of applications.', TRUE),
('GEMINI_2_5_FLASH', 'Gemini 2.0 Flash', 'Google', 'Google''s advanced language model optimized for various NLP tasks.', TRUE),
('GEMINI_2_5_FLASH_LITE', 'Gemini 2.0 Flash', 'Google', 'A state-of-the-art AI model designed for safe and reliable interactions.', TRUE),
('GEMINI_2_5_PRO', 'Gemini 2.0 Flash', 'Google', 'Google''s conversational AI model for generating human-like text.', TRUE),
('GEMINI_3_FLASH', 'Gemini 2.0 Flash', 'Google', 'The latest generation of OpenAI models with enhanced capabilities.', TRUE),
('LLAMA_4_SCOUT', 'Llama 4 Scout', 'Meta', 'Meta AI model tailored for specific use cases.', TRUE);

