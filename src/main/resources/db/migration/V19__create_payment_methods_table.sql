
CREATE TABLE IF NOT EXISTS payment_methods (
    id BIGSERIAL PRIMARY KEY,
    payment_key VARCHAR(50) NOT NULL UNIQUE,
    payment_name VARCHAR(100) NOT NULL,
    provider VARCHAR(100) ,
    description TEXT,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO payment_methods (payment_key, payment_name, provider, description, is_active) VALUES
('SEPAY', 'SePay', 'SePay', 'Payment via credit card using SePay gateway', TRUE),
('PAYOS', 'payOS', 'payOS', 'Payment via credit card using payOS gateway', TRUE);
