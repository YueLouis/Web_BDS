# HƯỚNG DẪN CHUYỂN ĐỔI VÀ CHẠY DỰ ÁN MAVEN

## 📋 Tổng quan

Dự án **Demo Bất Động Sản** đã được chuyển đổi từ static HTML sang Maven Web Application với cấu trúc chuẩn Java EE.

---

## 🛠 Yêu cầu trước khi bắt đầu

### 1. Cài đặt JDK 11 trở lên
- Download: https://www.oracle.com/java/technologies/javase-jdk11-downloads.html
- Hoặc dùng OpenJDK: https://adoptium.net/

**Kiểm tra:**
```bash
java -version
```

### 2. Cài đặt Maven
- Download: https://maven.apache.org/download.cgi
- Giải nén và thêm vào PATH

**Kiểm tra:**
```bash
mvn -version
```

### 3. Cài đặt Apache Tomcat (Optional)
- Download Tomcat 9: https://tomcat.apache.org/download-90.cgi
- Giải nén vào thư mục (ví dụ: C:\apache-tomcat-9.0.xx)

### 4. Cài đặt MySQL (Optional - nếu muốn dùng database)
- Download: https://dev.mysql.com/downloads/mysql/
- Hoặc dùng XAMPP

---

## 📁 Cấu trúc dự án mới

```
demobatdongsan/
├── pom.xml                          # Maven configuration
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/batdongsan/
│   │   │       ├── controller/      # Servlets
│   │   │       ├── model/           # Entities
│   │   │       ├── dao/             # Database access
│   │   │       └── service/         # Business logic
│   │   ├── resources/
│   │   │   └── database.sql         # SQL script
│   │   └── webapp/
│   │       ├── WEB-INF/
│   │       │   └── web.xml          # Web config
│   │       ├── css/
│   │       ├── js/
│   │       ├── images/
│   │       ├── font/
│   │       └── index.html
│   └── test/
│       └── java/                    # Unit tests
├── target/                          # Build output (auto-generated)
├── README.md
└── .gitignore
```

---

## 🚀 Hướng dẫn chạy dự án

### Cách 1: Sử dụng Maven Tomcat Plugin (Đơn giản nhất)

1. **Mở terminal/command prompt**

2. **Di chuyển vào thư mục dự án:**
```bash
cd "D:\Học kì 6 2025-2026\An toàn Web WASE\demobatdongsan\demobatdongsan"
```

3. **Build và chạy:**
```bash
mvn clean tomcat7:run
```

4. **Truy cập website:**
```
http://localhost:8080/batdongsan
```

5. **Dừng server:** Nhấn `Ctrl + C`

---

### Cách 2: Build WAR và deploy lên Tomcat

#### Bước 1: Build WAR file
```bash
cd "D:\Học kì 6 2025-2026\An toàn Web WASE\demobatdongsan\demobatdongsan"
mvn clean package
```

File WAR sẽ được tạo tại: `target/demo-batdongsan.war`

#### Bước 2: Copy WAR vào Tomcat
```bash
copy target\demo-batdongsan.war "C:\apache-tomcat-9.0.xx\webapps\"
```

#### Bước 3: Start Tomcat
- Windows: Chạy `C:\apache-tomcat-9.0.xx\bin\startup.bat`
- Linux/Mac: `./apache-tomcat-9.0.xx/bin/startup.sh`

#### Bước 4: Truy cập
```
http://localhost:8080/demo-batdongsan
```

#### Dừng Tomcat:
- Windows: Chạy `shutdown.bat`
- Linux/Mac: `./shutdown.sh`

---

### Cách 3: Chạy với IDE (Eclipse/IntelliJ IDEA)

#### Eclipse:
1. File → Import → Maven → Existing Maven Projects
2. Browse đến thư mục dự án
3. Right-click project → Run As → Maven build...
4. Goals: `clean tomcat7:run`
5. Run

#### IntelliJ IDEA:
1. File → Open → Chọn thư mục dự án
2. Maven projects được tự động import
3. Run → Edit Configurations → Add Maven
4. Command line: `clean tomcat7:run`
5. Run

---

## 💾 Cấu hình Database (Optional)

### Bước 1: Tạo database

1. Mở MySQL Workbench hoặc phpMyAdmin
2. Import file SQL:
```bash
src/main/resources/database.sql
```

Hoặc chạy lệnh:
```sql
mysql -u root -p < src/main/resources/database.sql
```

### Bước 2: Cấu hình kết nối

Mở file: `src/main/java/com/batdongsan/dao/DatabaseConnection.java`

Sửa thông tin kết nối:
```java
private static final String URL = "jdbc:mysql://localhost:3306/batdongsan_db?useSSL=false&serverTimezone=UTC";
private static final String USERNAME = "root";
private static final String PASSWORD = "your_password_here";
```

---

## 📝 Các lệnh Maven thường dùng

```bash
# Xóa build cũ
mvn clean

# Compile source code
mvn compile

# Chạy tests
mvn test

# Build WAR file (không chạy tests)
mvn package -DskipTests

# Build và install vào local repository
mvn install

# Clean + Build + Run
mvn clean tomcat7:run

# Build với verbose output
mvn clean install -X

# Kiểm tra dependencies
mvn dependency:tree
```

---

## 🔧 Troubleshooting

### Lỗi: "Port 8080 already in use"

**Giải pháp 1:** Tìm và kill process đang dùng port 8080
```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID <process_id> /F

# Linux/Mac
lsof -i :8080
kill -9 <PID>
```

**Giải pháp 2:** Đổi port trong `pom.xml`
```xml
<configuration>
    <port>8081</port>  <!-- Đổi sang port khác -->
    <path>/batdongsan</path>
</configuration>
```

---

### Lỗi: "JAVA_HOME not set"

**Windows:**
```bash
setx JAVA_HOME "C:\Program Files\Java\jdk-11.0.xx"
setx PATH "%PATH%;%JAVA_HOME%\bin"
```

**Linux/Mac:**
```bash
export JAVA_HOME=/usr/lib/jvm/java-11-openjdk
export PATH=$PATH:$JAVA_HOME/bin
```

---

### Lỗi: "Failed to execute goal ... maven-compiler-plugin"

Kiểm tra Java version:
```bash
java -version
javac -version
```

Đảm bảo JDK 11+ được cài đặt và JAVA_HOME đúng.

---

### Lỗi: "ClassNotFoundException: com.mysql.cj.jdbc.Driver"

Build lại project:
```bash
mvn clean install -U
```

Nếu vẫn lỗi, xóa `.m2/repository` và build lại:
```bash
rmdir /s "%USERPROFILE%\.m2\repository"
mvn clean install
```

---

### CSS/JS không load

Đảm bảo các file nằm đúng vị trí:
- CSS: `src/main/webapp/css/`
- JS: `src/main/webapp/js/`
- Images: `src/main/webapp/images/`

Và truy cập đúng URL:
```
http://localhost:8080/batdongsan/css/main.css
http://localhost:8080/batdongsan/js/main.js
```

---

## 📚 Tài liệu tham khảo

- [Maven Getting Started](https://maven.apache.org/guides/getting-started/)
- [Java Servlet Tutorial](https://www.oracle.com/java/technologies/servlet-technology.html)
- [Tomcat Documentation](https://tomcat.apache.org/tomcat-9.0-doc/)
- [MySQL Documentation](https://dev.mysql.com/doc/)

---

## 🎯 Các bước phát triển tiếp theo

1. **Kết nối Database**
   - Implement DAO classes
   - CRUD operations cho Property và Customer

2. **Tạo Admin Panel**
   - Login/Logout
   - Quản lý bất động sản
   - Xem danh sách khách hàng đăng ký

3. **API RESTful**
   - GET /api/properties - Lấy danh sách BĐS
   - GET /api/properties/{id} - Chi tiết BĐS
   - POST /api/register - Đăng ký khách hàng

4. **Security**
   - Input validation
   - SQL injection prevention
   - XSS protection
   - CSRF protection

5. **Advanced Features**
   - Search & Filter
   - Pagination
   - Image upload
   - Email notification

---

## 💡 Tips

- **Development mode:** Dùng `mvn tomcat7:run` để test nhanh
- **Production:** Build WAR và deploy lên Tomcat/Tomcat standalone
- **Hot reload:** Dùng JRebel hoặc DCEVM cho development
- **IDE:** Khuyến khích dùng IntelliJ IDEA Ultimate (có support tốt cho Java EE)

---

## 📧 Liên hệ

Nếu có vấn đề gì, hãy tạo issue hoặc liên hệ qua email.

**Good luck with your project! 🚀**
