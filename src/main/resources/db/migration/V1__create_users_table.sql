-- Migration: V1__create_users_table.sql
-- Description: Create users table for authentication and user management
-- Matches entity: com.example.AIMath.modules.user.entity.User

CREATE TABLE IF NOT EXISTS users (
    id VARCHAR(36) PRIMARY KEY,

    -- Authentication
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,

    -- Profile
    full_name VARCHAR(255),
    grade INT NOT NULL,

    -- Role
    role VARCHAR(20) NOT NULL,

    -- Timestamp
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    -- Indexes
    INDEX idx_email (email),
    INDEX idx_role (role),
    INDEX idx_grade (grade)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insert default admin user (password: Admin@01)
INSERT INTO users (id, email, password, full_name, grade, role, created_at)
VALUES (
        UUID(),
        'admin01@aimath.com',
        '$2a$12$ifOSn2XPxMIiiNyC/l7.G.cj1QnoBkfEVMLXZk5xGuwHB2uDXspSO',
        'System Admin 01',
        null,
        'ADMIN',
        CURRENT_TIMESTAMP
);