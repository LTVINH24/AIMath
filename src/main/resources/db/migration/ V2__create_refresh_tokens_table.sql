-- Migration: V2__create_refresh_tokens_table.sql
-- Description: Create refresh_tokens table for JWT token management
-- Matches entity: com.example.AIMath.modules.authentication.entity.RefreshToken

CREATE TABLE IF NOT EXISTS refresh_tokens (
    id VARCHAR(36) PRIMARY KEY,

    -- Token
    token VARCHAR(500) NOT NULL UNIQUE,

    -- Expiry
    expiry_date TIMESTAMP NOT NULL,

    -- Foreign key
    user_id VARCHAR(36) NOT NULL,

    CONSTRAINT fk_refresh_token_user
    FOREIGN KEY (user_id) REFERENCES users(id)
    ON DELETE CASCADE,

    -- Indexes
    INDEX idx_token (token),
    INDEX idx_user_id (user_id),
    INDEX idx_expiry_date (expiry_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;