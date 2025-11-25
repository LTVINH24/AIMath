-- Migration: V1__create_users_table.sql
-- Description: Create users table for authentication and user management
-- Matches entity: com.example.AIMath.modules.user.entity.User

-- Enable pgcrypto for gen_random_uuid()
CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE IF NOT EXISTS users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    -- Authentication
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,

    -- Profile
    full_name VARCHAR(255),
    grade INT,

    -- Role
    role VARCHAR(20) NOT NULL,

    -- Timestamp
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Indexes
CREATE INDEX IF NOT EXISTS idx_role ON users(role);
CREATE INDEX IF NOT EXISTS idx_grade ON users(grade);

-- Insert default admin user (password: Admin@01)
-- Insert default student user (password: Student@01)
INSERT INTO users (id, email, password, full_name, grade, role, created_at)
VALUES
(
    gen_random_uuid(),
    'admin01@aimath.com',
    '$2a$10$hWU3pQWbG4nR9OtU/eBHOO3iAXbiuZ494OCmdBWSzR6u5y5LVGHdG',
    'Admin 01',
    0,
    'ADMIN',
    CURRENT_TIMESTAMP
),
(
    gen_random_uuid(),
    'student01@aimath.com',
    '$2a$10$JssRZUKGbt20WKYeTNZs8uaJOfp/R/hEqLj21EDa1GNUOqXPxkh0m',
    'Student 01',
    1,
    'USER',
    CURRENT_TIMESTAMP
);
