# 🗄️ HƯỚNG DẪN SETUP DATABASE + INTELLIJ

## BƯỚC 1: TẠO DATABASE TRONG MYSQL WORKBENCH (5 phút)

### 1.1. Mở MySQL Workbench
- Click vào connection **"Local instance MySQL80"** (root@localhost:3306)
- Nhập password MySQL (nếu có)

### 1.2. Chạy script SQL
1. File → Open SQL Script...
2. Chọn file: `setup_database.sql` (trong thư mục project)
3. Hoặc copy toàn bộ nội dung file `setup_database.sql`
4. Paste vào SQL Editor
5. Click nút **"Execute"** (⚡ icon) hoặc Ctrl+Shift+Enter

### 1.3. Kiểm tra kết quả
Sau khi chạy xong, em sẽ thấy:
```
✅ Database 'batdongsan_db' created
✅ Table 'users' created (3 rows inserted)
✅ Table 'listings' created (4 rows inserted)
✅ Table 'customers' created (3 rows inserted)
```

### 1.4. Verify data
Chạy các query này để kiểm tra:
```sql
USE batdongsan_db;

SELECT * FROM users;
-- Kết quả: 3 users (admin, user1, user2)

SELECT * FROM listings;
-- Kết quả: 4 listings

SELECT * FROM customers;
-- Kết quả: 3 customers
```

---

## BƯỚC 2: CẤU HÌNH DATABASE TRONG PROJECT (2 phút)

### 2.1. Mở file `application.properties`
Đường dẫn: `src/main/resources/application.properties`

### 2.2. Cập nhật thông tin database
```properties
# Database Configuration
db.url=jdbc:mysql://localhost:3306/batdongsan_db?useSSL=false&serverTimezone=UTC
db.username=root
db.password=YOUR_MYSQL_PASSWORD_HERE
```

**Lưu ý:** 
- Nếu MySQL không có password: để trống `db.password=`
- Nếu có password: thay `YOUR_MYSQL_PASSWORD_HERE` bằng password thật

### 2.3. Lưu file (Ctrl+S)

---

## BƯỚC 3: MỞ PROJECT TRONG INTELLIJ (3 phút)

### 3.1. Mở IntelliJ IDEA
- File → Open
- Chọn file `pom.xml` trong thư mục:
  ```
  D:\Học kì 6 2025-2026\An toàn Web WASE\demobatdongsan\demobatdongsan\pom.xml
  ```
- Click **"Open as Project"**

### 3.2. Đợi IntelliJ import project
- IntelliJ sẽ tự động:
  - Detect Maven project
  - Download dependencies
  - Index files
- Đợi thanh progress bar hoàn thành (góc dưới phải)

### 3.3. Configure JDK
1. File → Project Structure (Ctrl+Alt+Shift+S)
2. Project Settings → Project
3. SDK: Chọn **"17 (java version 17.x.x)"**
4. Language level: **"17 - Sealed types, always-strict floating-point semantics"**
5. Click **Apply** → **OK**

---

## BƯỚC 4: KẾT NỐI DATABASE TRONG INTELLIJ (3 phút)

### 4.1. Mở Database Tool Window
- View → Tool Windows → Database (Alt+1)
- Hoặc click tab **"Database"** bên phải

### 4.2. Add MySQL Data Source
1. Click dấu **"+"** → Data Source → MySQL
2. Điền thông tin:
   ```
   Name: batdongsan_db (Local)
   Host: localhost (hoặc 127.0.0.1)
   Port: 3306
   Database: batdongsan_db
   User: root
   Password: <your_mysql_password>
   ```
3. Click **"Download missing driver"** (nếu có)
4. Click **"Test Connection"**
   - ✅ Thành công: "Successful"
   - ❌ Thất bại: kiểm tra lại user/password
5. Click **Apply** → **OK**

### 4.3. Browse Database
- Mở rộng connection → batdongsan_db → tables
- Em sẽ thấy:
  - 📊 users
  - 📊 listings
  - 📊 customers

---

## BƯỚC 5: BUILD VÀ CHẠY PROJECT (5 phút)

### 5.1. Build project với Maven
**Cách 1: Dùng Maven Tool Window**
1. View → Tool Windows → Maven (phải cạnh)
2. Mở rộng: demo-batdongsan → Lifecycle
3. Double-click **"clean"** → đợi xong
4. Double-click **"install"** → đợi build xong

**Cách 2: Dùng Terminal**
```bash
mvn clean install
```

### 5.2. Chạy server
**Cách 1: Maven Goal (Khuyên dùng)**
1. Maven Tool Window → Plugins → tomcat7
2. Double-click **"tomcat7:run"**
3. Đợi console hiện:
   ```
   [INFO] Running war on http://localhost:8080/batdongsan
   INFO: Starting ProtocolHandler ["http-bio-8080"]
   ```

**Cách 2: Terminal**
```bash
mvn tomcat7:run
```

### 5.3. Truy cập web
Mở trình duyệt:
```
http://localhost:8080/batdongsan/
```

---

## BƯỚC 6: TEST OWASP ENDPOINTS (5 phút)

### Test trong Postman hoặc curl:

**1. Test Login (A03 - SQL Injection)**
```bash
# Vulnerable mode
curl -X POST http://localhost:8080/batdongsan/api/login \
  -d "username=admin' OR '1'='1' --&password=x&mode=vulnerable"

# Secure mode
curl -X POST http://localhost:8080/batdongsan/api/login \
  -d "username=admin&password=password123&mode=secure"
```

**2. Test Search (A03 - SQL Injection)**
```bash
# Vulnerable
curl "http://localhost:8080/batdongsan/api/listings/search?keyword=' OR '1'='1&mode=vulnerable"

# Secure
curl "http://localhost:8080/batdongsan/api/listings/search?keyword=Quận 1&mode=secure"
```

**3. Test SSRF (A10)**
```bash
# Vulnerable
curl -X POST "http://localhost:8080/batdongsan/admin/fetch-image?url=http://127.0.0.1:8080&mode=vulnerable"

# Secure
curl -X POST "http://localhost:8080/batdongsan/admin/fetch-image?url=http://images.unsplash.com/test.jpg&mode=secure"
```

---

## 🎯 CHECKLIST HOÀN THÀNH

- [ ] MySQL Workbench kết nối OK
- [ ] Chạy script `setup_database.sql` thành công
- [ ] Database có 3 tables (users, listings, customers)
- [ ] File `application.properties` đã cấu hình đúng
- [ ] IntelliJ mở project từ `pom.xml`
- [ ] JDK 17 được configure
- [ ] Maven build thành công (mvn clean install)
- [ ] Database connection trong IntelliJ OK
- [ ] Server chạy được (mvn tomcat7:run)
- [ ] Web mở được: http://localhost:8080/batdongsan/
- [ ] Test được API endpoints

---

## ⚠️ TROUBLESHOOTING

### Lỗi "Access denied for user 'root'@'localhost'"
**Fix:** 
- Kiểm tra password MySQL trong `application.properties`
- Hoặc reset password MySQL:
  ```sql
  ALTER USER 'root'@'localhost' IDENTIFIED BY 'new_password';
  ```

### Lỗi "Unknown database 'batdongsan_db'"
**Fix:**
- Chạy lại script `setup_database.sql`
- Hoặc tạo manual:
  ```sql
  CREATE DATABASE batdongsan_db;
  ```

### Lỗi "Port 8080 already in use"
**Fix:**
- Tắt process đang dùng port 8080
- Hoặc đổi port trong `pom.xml`:
  ```xml
  <port>8081</port>
  ```

### Maven build lỗi
**Fix:**
1. IntelliJ → File → Invalidate Caches / Restart
2. Delete folder `target/`
3. Chạy lại: `mvn clean install`

### IntelliJ không thấy Maven Tool Window
**Fix:**
- View → Tool Windows → Maven
- Hoặc right-click `pom.xml` → Add as Maven Project

---

## 📊 KIỂM TRA KẾT QUẢ

### Trong MySQL Workbench:
```sql
USE batdongsan_db;

-- Check users
SELECT id, username, role, locked FROM users;

-- Check listings  
SELECT id, title, owner_id, status FROM listings;

-- Count records
SELECT 
    (SELECT COUNT(*) FROM users) as total_users,
    (SELECT COUNT(*) FROM listings) as total_listings,
    (SELECT COUNT(*) FROM customers) as total_customers;
```

Kết quả mong đợi:
```
total_users: 3
total_listings: 4
total_customers: 3
```

### Trong IntelliJ Console:
```
[INFO] Running war on http://localhost:8080/batdongsan
[INFO] Creating Tomcat server configuration
INFO: Starting service Tomcat
INFO: Starting Servlet Engine: Apache Tomcat/7.0.47
INFO: Starting ProtocolHandler ["http-bio-8080"]
```

### Trong Browser:
- ✅ Trang chủ load được
- ✅ CSS/JS load OK
- ✅ Không có error 500

---

## ✅ HOÀN THÀNH!

Giờ em có:
- ✅ Database setup xong
- ✅ Project chạy được trong IntelliJ
- ✅ 10 endpoints OWASP sẵn sàng test
- ✅ Sẵn sàng deploy lên Railway

**Next:**
- Test 10 lỗ hổng OWASP
- Screenshot vulnerable/secure
- Viết báo cáo

Good luck! 🚀
