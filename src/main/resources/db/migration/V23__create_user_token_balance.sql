
CREATE TABLE IF NOT EXISTS user_token_balance  (
   user_id UUID PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE,
   token_balance BIGINT NOT NULL DEFAULT 0,
   created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
   updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
   CONSTRAINT chk_token_balance_non_negative CHECK (token_balance >= 0)
);


