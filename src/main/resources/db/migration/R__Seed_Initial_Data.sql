-- Thêm các vai trò cơ bản
INSERT INTO roles (name) VALUES ('ROLE_ADMIN'), ('ROLE_USER')
ON CONFLICT (name) DO NOTHING;

-- Thêm các khối lớp
INSERT INTO grades (name, description) VALUES
('Lớp 1', 'Chương trình Toán Lớp 1'),
('Lớp 2', 'Chương trình Toán Lớp 2'),
('Lớp 3', 'Chương trình Toán Lớp 3'),
('Lớp 4', 'Chương trình Toán Lớp 4'),
('Lớp 5', 'Chương trình Toán Lớp 5')
ON CONFLICT (name) DO NOTHING;

-- Thêm hình thức thanh toán
INSERT INTO payment_methods (name, is_active) VALUES
('VNPAY', TRUE),
('MANUAL', TRUE) -- Cho admin thêm thủ công
ON CONFLICT (name) DO NOTHING;

-- Thêm model AI mặc định
INSERT INTO ai_models (model_name, is_active) VALUES
('DEFAULT_MODEL', TRUE)
ON CONFLICT (model_name) DO NOTHING;

-- Thêm thành tựu mẫu
INSERT INTO achievements (name, description, icon_url) VALUES
('Tân binh', 'Hoàn thành bài học đầu tiên', 'icon/tanbinh.png'),
('Chăm chỉ', 'Đăng nhập 5 ngày liên tiếp', 'icon/chamchi.png')
ON CONFLICT (name) DO NOTHING;
