
CREATE TABLE IF NOT EXISTS payment_packages (
    id BIGSERIAL PRIMARY KEY,
    package_key VARCHAR(50) NOT NULL UNIQUE,
    package_name VARCHAR(100) NOT NULL,
    token_amount INTEGER NOT NULL,
    price DECIMAL(15, 2) NOT NULL,
    description TEXT,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO payment_packages (package_key, package_name, token_amount, price, description, is_active) VALUES
('BASIC_50', 'Basic Package', 20, 50000, '20 tokens for basic usage', TRUE),
('STANDARD_100', 'Standard Package', 50, 100000, '50 tokens for regular users', TRUE),
('PREMIUM_200', 'Premium Package', 100, 200000, '100 tokens for premium users', TRUE);