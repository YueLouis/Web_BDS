# OWASP Top 10 Demo - Quick Summary

## ✅ Đã tạo đầy đủ code để demo 10 lỗ hổng OWASP Top 10 (2021)

### Files đã tạo:

#### Models
- `User.java` - User model với trường auth (login_attempts, locked)
- `Listing.java` - Listing model với owner_id cho access control

#### DAOs (có cả vulnerable và secure)
- `UserDAO.java` - A02, A03, A07
- `ListingDAO.java` - A01, A03, A09

#### Controllers
- `LoginServlet.java` - Login với SQLi demo (A02, A03, A07)
- `LogoutServlet.java` - Logout
- `ListingServlet.java` - CRUD listing (A01, A03)
- `UploadServlet.java` - File upload (A04, A08)
- `AdminFetchImageServlet.java` - SSRF demo (A10)

#### Utilities
- `SecurityLogger.java` - Logging cho A09

#### Database
- `database.sql` - Đã cập nhật với bảng users + listings

### OWASP Top 10 Coverage:

| # | Lỗ hổng | File demo | Endpoint vulnerable | Endpoint secure |
|---|---------|-----------|---------------------|-----------------|
| A01 | Broken Access Control | ListingServlet, ListingDAO | `DELETE /api/listings/{id}?mode=vulnerable` | `DELETE /api/listings/{id}?mode=secure` |
| A02 | Cryptographic Failures | UserDAO | `registerVulnerable()` plain text | `registerSecure()` BCrypt |
| A03 | Injection (SQLi) | UserDAO, ListingDAO | `?mode=vulnerable` concat SQL | `?mode=secure` PreparedStatement |
| A04 | Insecure Design | UploadServlet | No size/type limit | Size limit + whitelist |
| A05 | Security Misconfiguration | web.xml | Stacktrace exposure | Custom error pages |
| A06 | Vulnerable Components | pom.xml | Demo với version cũ | Update dependencies |
| A07 | Auth Failures | UserDAO | No rate limit | Lock sau 5 lần thất bại |
| A08 | Data Integrity | UploadServlet | No MIME check | MIME + extension validation |
| A09 | Logging Failures | SecurityLogger | Không log | Log đầy đủ |
| A10 | SSRF | AdminFetchImageServlet | Fetch any URL | Whitelist domain + block internal IP |

### Cách chạy:

1. **Cài đặt DB**:
```sql
mysql -u root -p < src/main/resources/database.sql
```

2. **Cấu hình** `application.properties`:
```properties
db.url=jdbc:mysql://localhost:3306/batdongsan_db
db.username=root
db.password=yourpassword
```

3. **Chạy app**:
```bash
# PowerShell (trong terminal IntelliJ hoặc CMD)
cd D:\path\to\project
mvn clean install
mvn tomcat9:run
```

4. **Test endpoints** - Mỗi endpoint có 2 mode:
   - `?mode=vulnerable` - Demo lỗ hổng
   - `?mode=secure` - Demo fix

### Test accounts:
```
Username: admin / Password: password123 (ADMIN)
Username: user1 / Password: password123 (USER)
Username: user2 / Password: password123 (USER)
```

### Demo nhanh từng lỗ hổng:

**A03 - SQLi**:
```bash
curl -X POST http://localhost:8080/batdongsan/api/login \
  -d "username=admin' OR '1'='1' --&password=x&mode=vulnerable"
```

**A01 - Access Control**:
```bash
# Login user1, xóa listing của user2
curl -X DELETE "http://localhost:8080/batdongsan/api/listings/1?mode=vulnerable"
```

**A10 - SSRF**:
```bash
curl -X POST "http://localhost:8080/batdongsan/admin/fetch-image?url=http://127.0.0.1:8080&mode=vulnerable"
```

### Báo cáo môn:
Dùng bảng trên + screenshot demo vulnerable/secure cho từng mục để pass môn.

---

## Lưu ý quan trọng:

⚠️ **Maven cần có trong PATH**:
```powershell
# Kiểm tra
mvn -v

# Nếu chưa có, thêm vào PATH:
# System Properties > Environment Variables > Path
# Thêm: D:\apache-maven-3.9.11-bin\apache-maven-3.9.11\bin
```

⚠️ **Build trước khi chạy** để Maven tải BCrypt và các lib khác:
```bash
mvn clean install
```

⚠️ **Chạy trong PowerShell/CMD mới** sau khi thêm Maven vào PATH.

Hoặc dùng **IntelliJ IDEA**:
1. Import project (Open `pom.xml`)
2. Maven tab → Lifecycle → `clean`, `install`
3. Maven tab → Plugins → tomcat9 → `tomcat9:run`
4. Browser: `http://localhost:8080/batdongsan/`

Done! 🎉
