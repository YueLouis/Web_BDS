# 🚀 SETUP NHANH CHO NHÓM

## Bước 1: Clone project từ GitHub

```bash
git clone https://github.com/YOUR_USERNAME/demo-batdongsan-owasp.git
cd demo-batdongsan-owasp
```

## Bước 2: Cài đặt dependencies

```bash
mvn clean install
```

## Bước 3: Setup database local (nếu muốn test local)

```sql
-- Chạy trong MySQL Workbench hoặc CLI
mysql -u root -p < src/main/resources/database.sql
```

## Bước 4: Cấu hình database

Tạo file `src/main/resources/application.properties`:
```properties
db.url=jdbc:mysql://localhost:3306/batdongsan_db
db.username=root
db.password=your_password
```

## Bước 5: Chạy local

```bash
mvn tomcat7:run
```

Truy cập: `http://localhost:8080/batdongsan/`

---

## Làm việc nhóm với Git

### Tạo branch mới
```bash
git checkout -b feature/ten-tinh-nang
```

### Commit và push
```bash
git add .
git commit -m "Mo ta thay doi"
git push origin feature/ten-tinh-nang
```

### Tạo Pull Request
1. Vào GitHub repo
2. Click "Compare & pull request"
3. Mô tả thay đổi
4. Assign reviewer
5. Merge sau khi review

---

## Test OWASP Top 10

### A01 - Access Control
```bash
curl -X DELETE "http://localhost:8080/batdongsan/api/listings/1?mode=vulnerable"
```

### A03 - SQL Injection
```bash
curl -X POST http://localhost:8080/batdongsan/api/login \
  -d "username=admin' OR '1'='1' --&password=x&mode=vulnerable"
```

### A10 - SSRF
```bash
curl -X POST "http://localhost:8080/batdongsan/admin/fetch-image?url=http://127.0.0.1:8080&mode=vulnerable"
```

---

## Phân công nhóm (gợi ý)

### Member 1: Setup + Infrastructure
- [ ] Setup Railway project
- [ ] Configure MySQL database
- [ ] Setup ENV variables
- [ ] Generate public domain
- [ ] Test deployment

### Member 2: OWASP A01-A03
- [ ] Test A01 - Broken Access Control
- [ ] Test A02 - Cryptographic Failures
- [ ] Test A03 - SQL Injection
- [ ] Screenshot vulnerable mode
- [ ] Screenshot secure mode
- [ ] Viết phần báo cáo A01-A03

### Member 3: OWASP A04-A07
- [ ] Test A04 - Insecure Design
- [ ] Test A05 - Security Misconfiguration
- [ ] Test A06 - Vulnerable Components
- [ ] Test A07 - Auth Failures
- [ ] Screenshot + báo cáo A04-A07

### Member 4: OWASP A08-A10 + Tổng hợp
- [ ] Test A08 - Data Integrity
- [ ] Test A09 - Logging Failures
- [ ] Test A10 - SSRF
- [ ] Screenshot + báo cáo A08-A10
- [ ] Tổng hợp báo cáo chung
- [ ] Review toàn bộ

---

## Công cụ cần thiết

- **Git**: https://git-scm.com/downloads
- **Maven**: Included in project (mvnw)
- **MySQL**: https://dev.mysql.com/downloads/
- **Postman**: https://www.postman.com/downloads/
- **Burp Suite**: https://portswigger.net/burp/communitydownload
- **VS Code/IntelliJ**: IDE

---

## Resources

- OWASP Top 10: https://owasp.org/Top10/
- Railway Docs: https://docs.railway.app
- Git Guide: https://git-scm.com/doc

---

## Liên hệ

- **GitHub Issues**: Tạo issue khi gặp bug
- **Discord/Telegram**: Group chat nhóm
- **Email**: [member emails]

Good luck team! 🎯
