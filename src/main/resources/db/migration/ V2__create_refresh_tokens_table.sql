-- Migration: V2__create_refresh_tokens_table.sql
-- Description: Create refresh_tokens table for JWT token management
-- Matches entity: com.example.AIMath.modules.authentication.entity.RefreshToken

CREATE TABLE IF NOT EXISTS refresh_tokens (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    -- Token
    token VARCHAR(500) NOT NULL UNIQUE,

    -- Expiry
    expiry_date TIMESTAMP WITH TIME ZONE NOT NULL,

    -- Foreign key
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE
);

-- Indexes
CREATE INDEX IF NOT EXISTS idx_token ON refresh_tokens(token);
CREATE INDEX IF NOT EXISTS idx_expiry_date ON refresh_tokens(expiry_date);
