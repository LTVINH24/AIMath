-- Kích hoạt extension để dùng UUID
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Bảng vai trò (ADMIN, USER)
CREATE TABLE roles (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

-- Bảng người dùng
CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    username VARCHAR(100) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255), -- Nullable cho đăng nhập social
    full_name VARCHAR(255),
    avatar_url TEXT,
    provider VARCHAR(50) NOT NULL DEFAULT 'local', -- 'local', 'google', 'facebook'
    provider_id VARCHAR(255), -- ID từ Google/Facebook
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Index để tăng tốc độ tìm kiếm
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_provider ON users(provider, provider_id);
