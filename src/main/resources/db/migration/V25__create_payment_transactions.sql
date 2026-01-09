
CREATE TABLE IF NOT EXISTS payment_transactions(
    id BIGSERIAL PRIMARY KEY,
    user_id UUID NOT NULL,
    order_code VARCHAR(500) NOT NULL UNIQUE,
    payment_package_id BIGINT REFERENCES payment_packages(id) ON DELETE SET NULL,
    amount DECIMAL(15, 2) NOT NULL,
    token_amount BIGINT NOT NULL,
    payment_method_id BIGINT REFERENCES payment_methods(id) ON DELETE SET NULL,
    gateway_transaction_id VARCHAR(500),
    payment_url TEXT,
    status VARCHAR(50) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_payment_transactions_user_created ON payment_transactions(user_id, created_at DESC);

