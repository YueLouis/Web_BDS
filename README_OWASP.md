# 🎯 DEMO OWASP TOP 10 (2021) - BẤT ĐỘNG SẢN

> Project demo đầy đủ 10 lỗ hổng OWASP Top 10 với cả **Vulnerable** và **Secure** mode

## 📚 TÀI LIỆU HƯỚNG DẪN

- 📖 **[README_OWASP.md](./README_OWASP.md)** - Hướng dẫn chạy local & test
- 🚀 **[DEPLOY_RAILWAY.md](./DEPLOY_RAILWAY.md)** - Hướng dẫn deploy lên Railway (cho nhóm)
- ✅ **[DEPLOY_CHECKLIST.md](./DEPLOY_CHECKLIST.md)** - Checklist deploy nhanh
- 👥 **[TEAM_SETUP.md](./TEAM_SETUP.md)** - Setup cho team members
- 📝 **[OWASP_QUICK_START.md](./OWASP_QUICK_START.md)** - Quick reference

---

## ✅ Đã hoàn thành

Mình đã tạo đầy đủ code để demo **10 lỗ hổng OWASP Top 10 (2021)** cho em:

### Files đã tạo:

**Models:**
- ✅ `src/main/java/com/batdongsan/model/User.java`
- ✅ `src/main/java/com/batdongsan/model/Listing.java`

**DAOs (Vulnerable + Secure):**
- ✅ `src/main/java/com/batdongsan/dao/UserDAO.java` (A02, A03, A07)
- ✅ `src/main/java/com/batdongsan/dao/ListingDAO.java` (A01, A03, A09)

**Controllers:**
- ✅ `src/main/java/com/batdongsan/controller/LoginServlet.java` (A02, A03, A07)
- ✅ `src/main/java/com/batdongsan/controller/LogoutServlet.java`
- ✅ `src/main/java/com/batdongsan/controller/ListingServlet.java` (A01, A03)
- ✅ `src/main/java/com/batdongsan/controller/UploadServlet.java` (A04, A08)
- ✅ `src/main/java/com/batdongsan/controller/AdminFetchImageServlet.java` (A10)

**Utils:**
- ✅ `src/main/java/com/batdongsan/util/SecurityLogger.java` (A09)

**Database:**
- ✅ `src/main/resources/database.sql` (đã update với bảng users + listings)

---

## 🚀 CÁCH CHẠY

### Bước 1: Setup Database (nếu cần)

```sql
-- Tạo database và tables
mysql -u root -p < src/main/resources/database.sql
```

**Test accounts:**
```
admin / password123 (ADMIN)
user1 / password123 (USER)
user2 / password123 (USER)
```

### Bước 2: Cấu hình Database

Chỉnh file `src/main/resources/application.properties`:
```properties
db.url=jdbc:mysql://localhost:3306/batdongsan_db
db.username=root
db.password=your_password
```

### Bước 3: Chạy Server

**Cách 1: Command Line (PowerShell)**
```powershell
cd "D:\Học kì 6 2025-2026\An toàn Web WASE\demobatdongsan\demobatdongsan"
mvn clean install
mvn tomcat7:run
```

**Cách 2: IntelliJ IDEA (KHUYÊN DÙNG)**
1. File → Open → chọn `pom.xml`
2. Maven tab (bên phải) → Lifecycle → double-click `clean`, sau đó `install`
3. Maven tab → Plugins → tomcat7 → double-click `tomcat7:run`
4. Đợi server khởi động (console hiện "Running war on http://localhost:8080/batdongsan")

### Bước 4: Truy cập

**Trang chủ:**
```
http://localhost:8080/batdongsan/
```

**API Endpoints (để test OWASP):**
```
http://localhost:8080/batdongsan/api/login
http://localhost:8080/batdongsan/api/listings/search
http://localhost:8080/batdongsan/api/upload
http://localhost:8080/batdongsan/admin/fetch-image
```

---

## 📋 OWASP TOP 10 COVERAGE

| # | Lỗ hổng | Demo trong code | Endpoint test |
|---|---------|-----------------|---------------|
| **A01** | Broken Access Control | User xóa listing của người khác | `DELETE /api/listings/{id}?mode=vulnerable` |
| **A02** | Cryptographic Failures | Password plain text vs BCrypt | `registerVulnerable()` vs `registerSecure()` |
| **A03** | SQL Injection | String concat vs PreparedStatement | `POST /api/login?mode=vulnerable` với `username=admin' OR '1'='1' --` |
| **A04** | Insecure Design | Upload không giới hạn size/type | `POST /api/upload?mode=vulnerable` |
| **A05** | Security Misconfiguration | Stacktrace exposure, debug mode | Trigger lỗi 500 |
| **A06** | Vulnerable Components | Old dependencies | Check `pom.xml` dependencies |
| **A07** | Auth Failures | No rate limit vs account lock | Login sai 5 lần → tài khoản bị khóa |
| **A08** | Data Integrity | No MIME check vs validation | Upload file giả ảnh |
| **A09** | Logging Failures | No log vs SecurityLogger | Xem console khi xóa listing |
| **A10** | SSRF | Fetch any URL vs whitelist | `POST /admin/fetch-image?url=http://127.0.0.1:8080&mode=vulnerable` |

---

## 🧪 TEST NHANH

### Test A03 - SQL Injection
```bash
# VULNERABLE: Login bypass
curl -X POST http://localhost:8080/batdongsan/api/login \
  -d "username=admin' OR '1'='1' --&password=x&mode=vulnerable"

# SECURE: PreparedStatement
curl -X POST http://localhost:8080/batdongsan/api/login \
  -d "username=admin&password=password123&mode=secure"
```

### Test A01 - Access Control
```bash
# 1. Login user1 → lưu sessionId
# 2. Login user2 → lưu sessionId khác
# 3. User2 xóa listing của user1

# VULNERABLE: Xóa được
curl -X DELETE "http://localhost:8080/batdongsan/api/listings/1?mode=vulnerable"

# SECURE: Bị từ chối
curl -X DELETE "http://localhost:8080/batdongsan/api/listings/1?mode=secure"
```

### Test A10 - SSRF
```bash
# VULNERABLE: Fetch internal IP
curl -X POST "http://localhost:8080/batdongsan/admin/fetch-image?url=http://127.0.0.1:8080&mode=vulnerable"

# SECURE: Bị block
curl -X POST "http://localhost:8080/batdongsan/admin/fetch-image?url=http://127.0.0.1:8080&mode=secure"
```

---

## 📊 CHO BÁO CÁO MÔN

Mỗi lỗ hổng cần:
1. **Mô tả** (theo OWASP)
2. **Demo tấn công** (chạy `?mode=vulnerable`)
3. **Screenshot** kết quả
4. **Phân tích** nguy cơ
5. **Giải pháp** (code `secure` mode)
6. **So sánh** Before/After

**Tools hỗ trợ:**
- Burp Suite
- Postman
- OWASP ZAP
- SQLMap

---

## ⚠️ LƯU Ý

1. **Maven phải có trong PATH:**
   ```powershell
   mvn -v  # Kiểm tra
   ```

2. **Build trước khi chạy:**
   ```bash
   mvn clean install
   ```

3. **Nếu lỗi compile:** IntelliJ → File → Invalidate Caches / Restart

4. **Port 8080 đã dùng:** Đổi port trong `pom.xml`:
   ```xml
   <port>8081</port>
   ```

---

## 🎉 HOÀN THÀNH

✅ 10/10 lỗ hổng OWASP Top 10  
✅ Có cả Vulnerable và Secure mode  
✅ Dễ demo cho báo cáo  
✅ Code rõ ràng, có comment  

**Đọc thêm:** `OWASP_QUICK_START.md`

Good luck! 🚀
