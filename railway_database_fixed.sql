-- =====================================================
-- SCRIPT CHO RAILWAY MYSQL - SAFE MODE FIXED
-- Chạy script này trong Railway MySQL connection
-- Database: railway (đã có sẵn trên Railway)
-- =====================================================

-- Sử dụng database railway có sẵn
USE railway;

-- =====================================================
-- TẠO TABLES (Nếu chưa có)
-- =====================================================

-- 1. Tạo bảng users (cho OWASP demo)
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

-- 2. Tạo bảng listings (tin đăng - cho OWASP A01 demo)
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

-- 3. Tạo bảng customers
CREATE TABLE IF NOT EXISTS customers (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    email VARCHAR(100),
    register_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20) DEFAULT 'NEW',
    notes TEXT,
    INDEX idx_phone (phone),
    INDEX idx_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- XÓA DỮ LIỆU CŨ (Nếu có)
-- FIX: Tắt safe mode và foreign key check tạm thời
-- =====================================================

SET SQL_SAFE_UPDATES = 0;
SET FOREIGN_KEY_CHECKS = 0;

-- Xóa data cũ để insert mới
TRUNCATE TABLE listings;
TRUNCATE TABLE users;
TRUNCATE TABLE customers;

-- Bật lại
SET FOREIGN_KEY_CHECKS = 1;
SET SQL_SAFE_UPDATES = 1;

-- =====================================================
-- INSERT DỮ LIỆU MẪU
-- =====================================================

-- Insert test users (A02 Demo: Plain text passwords - VULNERABLE)
INSERT INTO users (username, password, full_name, email, role, login_attempts, locked) VALUES
('admin', 'password123', 'Administrator', 'admin@batdongsan.com', 'ADMIN', 0, FALSE),
('user1', 'password123', 'User One', 'user1@example.com', 'USER', 0, FALSE),
('user2', 'password123', 'User Two', 'user2@example.com', 'USER', 0, FALSE);

-- Insert sample listings (A01 demo - access control)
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

-- =====================================================
-- VERIFY DỮ LIỆU
-- =====================================================

-- Kiểm tra database đang dùng
SELECT DATABASE() as 'Current Database';

-- Kiểm tra users
SELECT '========== USERS TABLE ==========' as '';
SELECT id, username, role, locked FROM users;

-- Kiểm tra listings
SELECT '========== LISTINGS TABLE ==========' as '';
SELECT id, title, location, owner_id FROM listings;

-- Kiểm tra customers
SELECT '========== CUSTOMERS TABLE ==========' as '';
SELECT id, name, phone, status FROM customers;

-- Count totals
SELECT '========== SUMMARY ==========' as '';
SELECT
    (SELECT COUNT(*) FROM users) as total_users,
    (SELECT COUNT(*) FROM listings) as total_listings,
    (SELECT COUNT(*) FROM customers) as total_customers;

-- =====================================================
-- HOÀN THÀNH!
-- =====================================================
-- ✅ Database: railway
-- ✅ Tables: users (3), listings (4), customers (3)
-- ✅ Safe mode fixed
--
-- Test accounts:
--   admin / password123 (ADMIN)
--   user1 / password123 (USER)
--   user2 / password123 (USER)
-- =====================================================
