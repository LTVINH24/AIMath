
CREATE TABLE IF NOT EXISTS token_transactions  (
    id BIGSERIAL PRIMARY KEY,
    user_id UUID NOT NULL,
    amount BIGINT NOT NULL,
    balance_after BIGINT NOT NULL,
    transaction_type VARCHAR(50) NOT NULL,
    reference_id BIGSERIAL,
    reference_type VARCHAR(50),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE INDEX IF NOT EXISTS idx_token_transactions_user_created ON token_transactions(user_id, created_at DESC);
CREATE INDEX IF NOT EXISTS idx_token_transactions_types ON token_transactions(transaction_type);
CREATE INDEX IF NOT EXISTS idx_token_transactions_reference_id ON token_transactions(reference_id);


