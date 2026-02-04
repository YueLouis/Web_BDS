# 🚀 HƯỚNG DẪN DEPLOY LÊN RAILWAY

## Tại sao chọn Railway?
- ✅ Miễn phí $5 credit/tháng
- ✅ Hỗ trợ MySQL database
- ✅ Deploy tự động từ GitHub
- ✅ 4 người trong nhóm dùng chung được

---

## 📋 CHUẨN BỊ

### 1. Tài khoản cần có:
- **GitHub** (để push code)
- **Railway** (đăng ký bằng GitHub): https://railway.app

### 2. Cài đặt Git (nếu chưa có):
```powershell
# Kiểm tra
git --version

# Download tại: https://git-scm.com/downloads
```

---

## 🔧 BƯỚC 1: CẤU HÌNH PROJECT CHO DEPLOY

### 1.1. Tạo Procfile (Railway biết cách chạy app)

Tạo file `Procfile` (không có extension) ở thư mục root:
```
web: java -jar target/demo-batdongsan.war
```

### 1.2. Sửa pom.xml để build executable WAR

Thêm plugin Spring Boot (hoặc dùng embedded Tomcat):

```xml
<build>
    <finalName>demo-batdongsan</finalName>
    <plugins>
        <!-- Maven Compiler Plugin -->
        <plugin>
            <groupId>org.apache.maven.plugins</groupId>
            <artifactId>maven-compiler-plugin</artifactId>
            <version>3.11.0</version>
            <configuration>
                <source>17</source>
                <target>17</target>
            </configuration>
        </plugin>

        <!-- Maven WAR Plugin -->
        <plugin>
            <groupId>org.apache.maven.plugins</groupId>
            <artifactId>maven-war-plugin</artifactId>
            <version>3.3.2</version>
            <configuration>
                <warSourceDirectory>src/main/webapp</warSourceDirectory>
                <failOnMissingWebXml>false</failOnMissingWebXml>
            </configuration>
        </plugin>

        <!-- Tomcat Embedded để chạy WAR standalone -->
        <plugin>
            <groupId>org.apache.tomcat.maven</groupId>
            <artifactId>tomcat7-maven-plugin</artifactId>
            <version>2.2</version>
            <configuration>
                <port>${port}</port>
                <path>/</path>
            </configuration>
        </plugin>
    </plugins>
</build>
```

### 1.3. Tạo file `railway.json` (Railway config)

```json
{
  "$schema": "https://railway.app/railway.schema.json",
  "build": {
    "builder": "NIXPACKS",
    "buildCommand": "mvn clean package -DskipTests"
  },
  "deploy": {
    "startCommand": "java -jar target/demo-batdongsan.war",
    "restartPolicyType": "ON_FAILURE",
    "restartPolicyMaxRetries": 10
  }
}
```

### 1.4. Cập nhật `application.properties` đọc từ ENV

Sửa file `src/main/resources/application.properties`:
```properties
# Database configuration - đọc từ Railway ENV
db.url=${DATABASE_URL:jdbc:mysql://localhost:3306/batdongsan_db}
db.username=${DATABASE_USERNAME:root}
db.password=${DATABASE_PASSWORD:}
```

### 1.5. Sửa `DatabaseConnection.java` để đọc ENV

```java
package com.batdongsan.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = System.getenv("DATABASE_URL") != null 
        ? System.getenv("DATABASE_URL") 
        : "jdbc:mysql://localhost:3306/batdongsan_db";
    
    private static final String USERNAME = System.getenv("DATABASE_USERNAME") != null 
        ? System.getenv("DATABASE_USERNAME") 
        : "root";
    
    private static final String PASSWORD = System.getenv("DATABASE_PASSWORD") != null 
        ? System.getenv("DATABASE_PASSWORD") 
        : "";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC Driver not found", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    // ... existing methods ...
}
```

---

## 🚀 BƯỚC 2: PUSH CODE LÊN GITHUB

### 2.1. Tạo repository mới trên GitHub
1. Vào https://github.com → New repository
2. Tên: `demo-batdongsan-owasp`
3. Public (để team access)
4. ✅ Không tick "Initialize with README" (vì đã có code)

### 2.2. Push code lên GitHub

```powershell
# Di chuyển vào thư mục project
cd "D:\Học kì 6 2025-2026\An toàn Web WASE\demobatdongsan\demobatdongsan"

# Khởi tạo Git (nếu chưa có)
git init

# Tạo .gitignore
echo "target/
.idea/
*.iml
node_modules/
.env" > .gitignore

# Add tất cả files
git add .

# Commit
git commit -m "Initial commit - OWASP Top 10 Demo"

# Thêm remote (thay YOUR_USERNAME bằng username GitHub của em)
git remote add origin https://github.com/YOUR_USERNAME/demo-batdongsan-owasp.git

# Push
git push -u origin main
```

**Nếu bị lỗi branch:** 
```powershell
git branch -M main
git push -u origin main
```

---

## 🌐 BƯỚC 3: DEPLOY LÊN RAILWAY

### 3.1. Tạo project mới trên Railway
1. Vào https://railway.app → Login bằng GitHub
2. Click **"New Project"**
3. Chọn **"Deploy from GitHub repo"**
4. Chọn repository `demo-batdongsan-owasp`
5. Railway sẽ tự động detect Maven và build

### 3.2. Thêm MySQL Database
1. Trong project Railway → Click **"New"** → **"Database"** → **"Add MySQL"**
2. Railway tự động tạo database và set ENV variables:
   - `DATABASE_URL`
   - `MYSQL_DATABASE`
   - `MYSQL_USER`
   - `MYSQL_PASSWORD`

### 3.3. Cấu hình ENV variables
1. Click vào service **demo-batdongsan-owasp**
2. Tab **"Variables"** → Add:
   ```
   DATABASE_URL=mysql://<MYSQLHOST>:<MYSQLPORT>/<MYSQL_DATABASE>
   DATABASE_USERNAME=<MYSQL_USER>
   DATABASE_PASSWORD=<MYSQL_PASSWORD>
   PORT=8080
   ```
   (Railway tự động fill các giá trị từ MySQL service)

### 3.4. Import database schema
1. Click vào MySQL service → **"Connect"** → Copy connection string
2. Dùng MySQL Workbench hoặc CLI:
   ```bash
   mysql -h <host> -u <user> -p <database> < src/main/resources/database.sql
   ```

### 3.5. Deploy!
- Railway tự động deploy khi push code
- Hoặc click **"Deploy"** trong dashboard
- Đợi 2-3 phút build xong

### 3.6. Lấy URL public
- Click vào service → Tab **"Settings"** → **"Generate Domain"**
- URL sẽ có dạng: `https://demo-batdongsan-owasp.up.railway.app`

---

## 👥 BƯỚC 4: CHO TEAM TRUY CẬP

### Cách 1: Chia sẻ Railway Project (Khuyên dùng)
1. Railway dashboard → Project Settings → **"Members"**
2. Invite 3 bạn còn lại bằng email/GitHub
3. Tất cả đều xem logs, redeploy, chỉnh ENV

### Cách 2: Chia sẻ GitHub Repo
1. GitHub repo → Settings → **"Collaborators"**
2. Add 3 bạn
3. Họ push code → Railway auto deploy

### Cách 3: Chỉ chia sẻ URL (nếu chỉ cần test)
- Gửi link public: `https://your-app.up.railway.app/batdongsan`
- 4 người đều test được

---

## 🧪 BƯỚC 5: TEST SAU KHI DEPLOY

### Test API endpoints:
```bash
# Login (A03 - SQLi)
curl -X POST https://your-app.up.railway.app/batdongsan/api/login \
  -d "username=admin&password=password123&mode=secure"

# Search (A03)
curl "https://your-app.up.railway.app/batdongsan/api/listings/search?keyword=Quận 1&mode=secure"

# SSRF (A10)
curl -X POST "https://your-app.up.railway.app/batdongsan/admin/fetch-image?url=http://127.0.0.1&mode=vulnerable"
```

---

## 📊 QUẢN LÝ NHÓM

### Ai làm gì?
- **Member 1**: Setup Railway + Database
- **Member 2**: Test A01, A02, A03
- **Member 3**: Test A04, A05, A06, A07
- **Member 4**: Test A08, A09, A10 + viết báo cáo

### Workflow làm việc:
1. Tạo branch mới:
   ```bash
   git checkout -b feature/a01-access-control
   ```
2. Code + test local
3. Push branch:
   ```bash
   git push origin feature/a01-access-control
   ```
4. Tạo Pull Request trên GitHub
5. Review → Merge vào `main`
6. Railway auto deploy

---

## ⚠️ LƯU Ý

### Railway Free Tier:
- ✅ $5 credit/tháng (đủ dùng)
- ✅ 500 hours/tháng
- ⚠️ Sleep sau 30 phút không dùng (wake up tự động khi access)

### Nếu hết credit:
- **Render.com** (free, nhưng chậm hơn)
- **Heroku** (cần thẻ credit, nhưng free)
- **Vercel** (cho static + serverless)

### Bảo mật khi deploy:
1. **KHÔNG** commit password/secret vào Git
2. Dùng ENV variables cho sensitive data
3. Tắt `mode=vulnerable` trên production (hoặc thêm auth check)

---

## 🎯 CHECKLIST DEPLOY

- [ ] Tạo GitHub repo
- [ ] Push code lên GitHub
- [ ] Đăng ký Railway
- [ ] Deploy từ GitHub
- [ ] Thêm MySQL database
- [ ] Set ENV variables
- [ ] Import database schema
- [ ] Generate public domain
- [ ] Invite team members
- [ ] Test tất cả 10 endpoints OWASP
- [ ] Ghi URL vào báo cáo

---

## 🆘 TROUBLESHOOTING

### Build failed trên Railway:
```bash
# Check logs trong Railway dashboard
# Thường do:
- Thiếu Java 17
- Maven dependency lỗi
- Database connection fail
```

**Fix:**
- Thêm `nixpacks.toml`:
  ```toml
  [phases.setup]
  nixPkgs = ["jdk17"]
  ```

### Database connection timeout:
- Check ENV variables đúng chưa
- MySQL service có running không
- Thử connect local trước

### App không start:
- Check port: Railway tự động assign PORT
- Đổi `server.port=${PORT:8080}` trong config

---

## ✅ XONG!

Sau khi deploy xong, team có:
- ✅ URL public để test
- ✅ Shared database
- ✅ Auto deploy khi push code
- ✅ Logs xem lỗi
- ✅ 4 người làm song song được

**URL demo sẽ có dạng:**
```
https://demo-batdongsan-owasp.up.railway.app/batdongsan/
```

Gửi link này cho cô + nộp báo cáo! 🎉

---

**Hỗ trợ thêm:**
- Railway Docs: https://docs.railway.app
- Discord: https://discord.gg/railway

Good luck nhóm em! 🚀
