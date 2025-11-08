-- Các gói đăng ký
CREATE TABLE subscription_packages (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    price DECIMAL(10, 2) NOT NULL,
    duration_days INT NOT NULL -- 30 ngày, 90 ngày, 365 ngày
);

-- Các hình thức thanh toán (VNPAY, MOMO...)
CREATE TABLE payment_methods (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    is_active BOOLEAN NOT NULL DEFAULT TRUE
);

-- Trạng thái giao dịch
CREATE TYPE transaction_status AS ENUM ('PENDING', 'COMPLETED', 'FAILED');

-- Lịch sử giao dịch
CREATE TABLE user_transactions (
    id BIGSERIAL PRIMARY KEY,
    user_id UUID NOT NULL,
    package_id INT NOT NULL,
    payment_method_id INT NOT NULL,
    amount DECIMAL(10, 2) NOT NULL,
    status transaction_status NOT NULL DEFAULT 'PENDING',
    transaction_code VARCHAR(255) UNIQUE, -- Mã giao dịch từ bên thứ 3
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_package
        FOREIGN KEY(package_id)
        REFERENCES subscription_packages(id),
    CONSTRAINT fk_payment_method
        FOREIGN KEY(payment_method_id)
        REFERENCES payment_methods(id)
);

-- Bảng lưu trạng thái đăng ký của user
CREATE TABLE user_subscriptions (
    id BIGSERIAL PRIMARY KEY,
    user_id UUID NOT NULL UNIQUE, -- Mỗi user chỉ có 1 subscription
    package_id INT NOT NULL,
    start_date TIMESTAMP WITH TIME ZONE NOT NULL,
    end_date TIMESTAMP WITH TIME ZONE NOT NULL,
    transaction_id BIGINT NOT NULL,
    CONSTRAINT fk_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_package
        FOREIGN KEY(package_id)
        REFERENCES subscription_packages(id),
    CONSTRAINT fk_transaction
        FOREIGN KEY(transaction_id)
        REFERENCES user_transactions(id)
);

-- Index
CREATE INDEX idx_user_subscriptions_end_date ON user_subscriptions(end_date);
