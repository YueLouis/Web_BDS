-- Database: batdongsan_db
-- Tạo và cấu hình database cho ứng dụng bất động sản

-- Tạo database
CREATE DATABASE IF NOT EXISTS batdongsan_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE batdongsan_db;

-- Bảng khách hàng đăng ký thông tin
CREATE TABLE IF NOT EXISTS customers (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    email VARCHAR(100),
    register_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20) DEFAULT 'NEW' COMMENT 'NEW, CONTACTED, CONVERTED',
    notes TEXT,
    INDEX idx_phone (phone),
    INDEX idx_email (email),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Bảng bất động sản
CREATE TABLE IF NOT EXISTS properties (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(200) NOT NULL,
    type VARCHAR(50) COMMENT 'apartment, villa, townhouse, land',
    address VARCHAR(300),
    district VARCHAR(100),
    city VARCHAR(100),
    area DOUBLE COMMENT 'Diện tích (m2)',
    price DOUBLE COMMENT 'Giá (VND)',
    bedrooms INT,
    bathrooms INT,
    floors INT COMMENT 'Số tầng',
    description TEXT,
    image_url VARCHAR(500),
    status VARCHAR(20) DEFAULT 'available' COMMENT 'available, reserved, sold',
    featured BOOLEAN DEFAULT FALSE COMMENT 'Dự án nổi bật',
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_type (type),
    INDEX idx_status (status),
    INDEX idx_featured (featured),
    INDEX idx_city (city)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Bảng hình ảnh bất động sản
CREATE TABLE IF NOT EXISTS property_images (
    id INT PRIMARY KEY AUTO_INCREMENT,
    property_id INT NOT NULL,
    image_url VARCHAR(500) NOT NULL,
    is_primary BOOLEAN DEFAULT FALSE,
    display_order INT DEFAULT 0,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (property_id) REFERENCES properties(id) ON DELETE CASCADE,
    INDEX idx_property (property_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Bảng tiện ích
CREATE TABLE IF NOT EXISTS utilities (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    icon VARCHAR(100),
    description TEXT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Bảng tiện ích của bất động sản
CREATE TABLE IF NOT EXISTS property_utilities (
    property_id INT NOT NULL,
    utility_id INT NOT NULL,
    PRIMARY KEY (property_id, utility_id),
    FOREIGN KEY (property_id) REFERENCES properties(id) ON DELETE CASCADE,
    FOREIGN KEY (utility_id) REFERENCES utilities(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Bảng người dùng (admin) - Enhanced for OWASP demo
CREATE TABLE IF NOT EXISTS users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100),
    email VARCHAR(100),
    role VARCHAR(20) DEFAULT 'USER' COMMENT 'ADMIN, USER',
    active BOOLEAN DEFAULT TRUE,
    login_attempts INT DEFAULT 0 COMMENT 'A07: Track failed login attempts',
    locked BOOLEAN DEFAULT FALSE COMMENT 'A07: Account locking',
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_login TIMESTAMP NULL,
    INDEX idx_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Bảng listings (tin đăng) - For OWASP A01 access control demo
CREATE TABLE IF NOT EXISTS listings (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    price DECIMAL(15, 2),
    location VARCHAR(200),
    owner_id INT NOT NULL COMMENT 'A01: For access control check',
    image_url VARCHAR(500) COMMENT 'A08: For file upload demo',
    status VARCHAR(20) DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (owner_id) REFERENCES users(id),
    INDEX idx_owner (owner_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insert dữ liệu mẫu cho utilities
INSERT INTO utilities (name, icon, description) VALUES
('Hồ bơi', 'fa-swimming-pool', 'Hồ bơi chung cư'),
('Gym', 'fa-dumbbell', 'Phòng tập gym hiện đại'),
('Sân tennis', 'fa-table-tennis', 'Sân tennis chuyên nghiệp'),
('Công viên', 'fa-tree', 'Công viên cây xanh'),
('Siêu thị', 'fa-shopping-cart', 'Siêu thị mini'),
('Bãi đỗ xe', 'fa-car', 'Bãi đỗ xe rộng rãi'),
('An ninh 24/7', 'fa-shield-alt', 'An ninh 24/7'),
('Sân chơi trẻ em', 'fa-child', 'Sân chơi trẻ em an toàn');

-- Insert dữ liệu mẫu cho properties
INSERT INTO properties (name, type, address, district, city, area, price, bedrooms, bathrooms, floors, description, image_url, status, featured) VALUES
('Căn hộ cao cấp Vista Verde', 'apartment', '81 Trường Lưu', 'Quận 9', 'TP. Hồ Chí Minh', 85.5, 3200000000, 3, 2, 1, 'Căn hộ cao cấp với đầy đủ tiện nghi, view đẹp, không gian thoáng mát', 'images/img_1.jpg', 'available', TRUE),
('Biệt thự Thảo Điền', 'villa', 'Khu Thảo Điền', 'Quận 2', 'TP. Hồ Chí Minh', 250, 15000000000, 5, 4, 3, 'Biệt thự sang trọng tại khu vực đắc địa Thảo Điền', 'images/img2.jpg', 'available', TRUE),
('Nhà phố Bình Thạnh', 'townhouse', '123 Đinh Bộ Lĩnh', 'Bình Thạnh', 'TP. Hồ Chí Minh', 120, 7500000000, 4, 3, 3, 'Nhà phố đẹp, vị trí thuận lợi gần trung tâm', 'images/ground_img_1.jpg', 'available', FALSE),
('Đất nền Nhơn Trạch', 'land', 'KCN Nhơn Trạch', 'Nhơn Trạch', 'Đồng Nai', 100, 2000000000, 0, 0, 0, 'Đất nền khu công nghiệp, tiềm năng phát triển cao', 'images/ground_img_2.jpg', 'available', FALSE);

-- Insert admin user (password: admin123)
-- Note: Trong thực tế cần hash password bằng BCrypt
INSERT INTO users (username, password, full_name, email, role) VALUES
('admin', 'admin123', 'Administrator', 'admin@batdongsan.com', 'ADMIN');

-- Insert OWASP demo users
-- A02 Demo: Plain text passwords (VULNERABLE)
INSERT INTO users (username, password, full_name, email, role, login_attempts, locked) VALUES
('user1', 'password123', 'User One', 'user1@example.com', 'USER', 0, FALSE),
('user2', 'password123', 'User Two', 'user2@example.com', 'USER', 0, FALSE);

-- For A02 SECURE demo: Update passwords to BCrypt hash
-- BCrypt hash of 'password123' (rounds=12): $2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewY5GyYIR.KeQgKi
-- Uncomment below to test secure mode:
-- UPDATE users SET password = '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewY5GyYIR.KeQgKi' WHERE username IN ('admin', 'user1', 'user2');

-- Insert sample listings for A01 demo
INSERT INTO listings (title, description, price, location, owner_id, status) VALUES
('Căn hộ Quận 1 cao cấp', 'Căn hộ 2PN, view sông, đầy đủ nội thất', 5000000000, 'Quận 1, TP.HCM', 2, 'ACTIVE'),
('Nhà phố Thủ Đức', 'Nhà 1 trệt 2 lầu, diện tích 4x15m', 8000000000, 'Thủ Đức, TP.HCM', 2, 'ACTIVE'),
('Biệt thự Quận 7', 'Biệt thự sang trọng có hồ bơi riêng', 15000000000, 'Quận 7, TP.HCM', 3, 'ACTIVE'),
('Đất nền Bình Chánh', 'Đất nền SHR 100m2 gần KCN', 2000000000, 'Bình Chánh, TP.HCM', 3, 'ACTIVE');

-- Insert sample customers
INSERT INTO customers (name, phone, email, status) VALUES
('Nguyễn Văn A', '0901234567', 'nguyenvana@email.com', 'NEW'),
('Trần Thị B', '0912345678', 'tranthib@email.com', 'CONTACTED'),
('Lê Văn C', '0923456789', 'levanc@email.com', 'NEW');
