
CREATE TABLE IF NOT EXISTS user_devices (
   id BIGSERIAL PRIMARY KEY,
   user_id UUID NOT NULL REFERENCES users(id),
   fcm_token TEXT NOT NULL,
   device_type VARCHAR(20),
   last_updated TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
   CONSTRAINT uq_token UNIQUE (fcm_token)
);
CREATE INDEX idx_user_devices_user_id ON user_devices(user_id);



