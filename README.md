# 🏠 Web Bất Động Sản - OWASP Top 10 Demo

> **Demo đầy đủ 10 lỗ hổng OWASP Top 10 (2021)** với cả Vulnerable và Secure mode cho môn An toàn Web

[![Java](https://img.shields.io/badge/Java-17-orange)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.9+-blue)](https://maven.apache.org/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0+-blue)](https://www.mysql.com/)

Dự án website bất động sản được chuyển đổi từ static HTML sang Maven Web Application.

## Cấu trúc dự án

```
demo-batdongsan/
├── pom.xml                          # Maven configuration
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── batdongsan/
│   │   │           ├── controller/  # Servlets
│   │   │           │   ├── HomeServlet.java
│   │   │           │   └── RegisterServlet.java
│   │   │           ├── model/       # POJOs
│   │   │           │   ├── Customer.java
│   │   │           │   └── Property.java
│   │   │           ├── dao/         # Database Access
│   │   │           │   └── DatabaseConnection.java
│   │   │           └── service/     # Business Logic
│   │   ├── resources/               # Properties, config files
│   │   └── webapp/                  # Web resources
│   │       ├── WEB-INF/
│   │       │   └── web.xml
│   │       ├── index.html
│   │       ├── css/
│   │       ├── js/
│   │       ├── images/
│   │       └── font/
│   └── test/
│       └── java/                    # Test classes
└── target/                          # Build output (generated)
```

## Yêu cầu hệ thống

- **JDK**: 11 hoặc cao hơn
- **Maven**: 3.6 hoặc cao hơn
- **Server**: Apache Tomcat 9.0 hoặc cao hơn
- **Database** (optional): MySQL 8.0

## Cài đặt

### 1. Kiểm tra Java và Maven

```bash
java -version
mvn -version
```

### 2. Build project

```bash
# Di chuyển vào thư mục project
cd "D:\Học kì 6 2025-2026\An toàn Web WASE\demobatdongsan\demobatdongsan"

# Clean và build
mvn clean install
```

### 3. Chạy với Tomcat Maven Plugin

```bash
# Chạy trực tiếp với Tomcat embedded
mvn tomcat7:run

# Hoặc
mvn clean tomcat7:run
```

Sau đó truy cập: http://localhost:8080/batdongsan

### 4. Deploy lên Tomcat Server

#### Cách 1: Copy file WAR
```bash
# Build WAR file
mvn clean package

# File WAR sẽ được tạo tại: target/demo-batdongsan.war
# Copy file này vào thư mục webapps của Tomcat
copy target\demo-batdongsan.war "C:\Program Files\Apache Software Foundation\Tomcat 9.0\webapps\"
```

#### Cách 2: Sử dụng Maven Tomcat Plugin
Cấu hình trong `pom.xml` và chạy:
```bash
mvn tomcat7:deploy
```

## Cấu hình Database (Optional)

### 1. Tạo database MySQL

```sql
CREATE DATABASE batdongsan_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE batdongsan_db;

-- Bảng khách hàng đăng ký
CREATE TABLE customers (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    email VARCHAR(100),
    register_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20) DEFAULT 'NEW'
);

-- Bảng bất động sản
CREATE TABLE properties (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(200) NOT NULL,
    type VARCHAR(50),
    address VARCHAR(300),
    area DOUBLE,
    price DOUBLE,
    bedrooms INT,
    bathrooms INT,
    description TEXT,
    image_url VARCHAR(500),
    status VARCHAR(20) DEFAULT 'available',
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### 2. Cấu hình kết nối

Cập nhật thông tin database trong file `DatabaseConnection.java`:
```java
private static final String URL = "jdbc:mysql://localhost:3306/batdongsan_db?useSSL=false&serverTimezone=UTC";
private static final String USERNAME = "root";
private static final String PASSWORD = "your_password";
```

## Các API Endpoints

- `GET /` hoặc `/index.html` - Trang chủ
- `GET /home` - Trang chủ (qua servlet)
- `POST /api/register` - Đăng ký thông tin khách hàng

### Ví dụ sử dụng API Register:

```javascript
fetch('/batdongsan/api/register', {
    method: 'POST',
    headers: {
        'Content-Type': 'application/x-www-form-urlencoded',
    },
    body: 'name=Nguyen Van A&phone=0123456789&email=test@example.com'
})
.then(response => response.json())
.then(data => console.log(data));
```

## Các lệnh Maven hữu ích

```bash
# Clean project
mvn clean

# Compile code
mvn compile

# Run tests
mvn test

# Package (tạo WAR file)
mvn package

# Install vào local repository
mvn install

# Clean và install
mvn clean install

# Skip tests khi build
mvn clean install -DskipTests

# Chạy với Tomcat
mvn tomcat7:run

# Deploy lên Tomcat
mvn tomcat7:deploy

# Undeploy
mvn tomcat7:undeploy

# Redeploy
mvn tomcat7:redeploy
```

## Cấu trúc Maven cơ bản

### Dependencies chính:
- **javax.servlet-api**: Servlet API
- **javax.servlet.jsp-api**: JSP API
- **jstl**: JSP Standard Tag Library
- **mysql-connector-java**: MySQL driver
- **gson**: JSON processing

### Plugins:
- **maven-compiler-plugin**: Compile Java code
- **maven-war-plugin**: Package WAR file
- **tomcat7-maven-plugin**: Run/Deploy với Tomcat

## Phát triển tiếp

### Thêm chức năng mới:

1. **Tạo Model** trong `src/main/java/com/batdongsan/model/`
2. **Tạo DAO** trong `src/main/java/com/batdongsan/dao/`
3. **Tạo Service** trong `src/main/java/com/batdongsan/service/`
4. **Tạo Servlet/Controller** trong `src/main/java/com/batdongsan/controller/`
5. **Cấu hình URL mapping** trong `web.xml` hoặc dùng annotation `@WebServlet`

### Ví dụ thêm servlet mới:

```java
package com.batdongsan.controller;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/api/properties")
public class PropertyServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        // Your code here
    }
}
```

## Troubleshooting

### Lỗi: "Port 8080 already in use"
```bash
# Đổi port trong pom.xml hoặc stop process đang dùng port 8080
netstat -ano | findstr :8080
taskkill /PID <process_id> /F
```

### Lỗi: "Failed to execute goal ... maven-compiler-plugin"
- Kiểm tra JDK version
- Cập nhật `maven.compiler.source` và `maven.compiler.target` trong `pom.xml`

### Lỗi: "ClassNotFoundException: com.mysql.cj.jdbc.Driver"
```bash
# Reinstall dependencies
mvn clean install -U
```

## Tài liệu tham khảo

- [Maven Official Documentation](https://maven.apache.org/guides/)
- [Servlet API Documentation](https://javaee.github.io/servlet-spec/)
- [Tomcat Documentation](http://tomcat.apache.org/tomcat-9.0-doc/)

## Tác giả

Demo Bất Động Sản - Maven Web Application

## License

Free to use for educational purposes
