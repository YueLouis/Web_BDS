# QUICK START - Chạy dự án nhanh

## ✅ Đã hoàn thành

Dự án của bạn đã được chuyển đổi thành công từ static HTML sang Maven Web Application!

## 📂 Những gì đã được tạo:

### 1. File cấu hình Maven
- ✅ `pom.xml` - Cấu hình Maven với tất cả dependencies cần thiết

### 2. Cấu trúc thư mục Java
```
src/main/java/com/batdongsan/
├── controller/
│   ├── HomeServlet.java        # Servlet trang chủ
│   └── RegisterServlet.java    # Servlet đăng ký khách hàng
├── model/
│   ├── Customer.java           # Model khách hàng
│   └── Property.java           # Model bất động sản
├── dao/
│   └── DatabaseConnection.java # Kết nối database
└── service/                    # (Để phát triển tiếp)
```

### 3. Web resources
```
src/main/webapp/
├── WEB-INF/
│   └── web.xml              # Cấu hình web application
├── index.html               # Trang chủ (đã update dùng CDN)
├── css/                     # Đã copy
├── js/                      # Đã copy
├── images/                  # Đã copy
└── font/                    # Đã copy
```

### 4. Database
- ✅ `src/main/resources/database.sql` - Script tạo database MySQL

### 5. Tài liệu
- ✅ `README.md` - Tài liệu chi tiết dự án
- ✅ `SETUP_GUIDE.md` - Hướng dẫn setup và troubleshooting
- ✅ `.gitignore` - Git ignore file

---

## 🚀 CHẠY DỰ ÁN NGAY (3 bước)

### Bước 1: Kiểm tra JDK và Maven
```bash
java -version
mvn -version
```
> Nếu chưa có → Cài JDK 11+ và Maven 3.6+

### Bước 2: Build project
```bash
cd "D:\Học kì 6 2025-2026\An toàn Web WASE\demobatdongsan\demobatdongsan"
mvn clean install
```

### Bước 3: Chạy với Tomcat
```bash
mvn tomcat7:run
```

### Bước 4: Mở trình duyệt
```
http://localhost:8080/batdongsan
```

**XEM XONG!** 🎉

---

## 📋 Nếu gặp lỗi

### Port 8080 đã được sử dụng?
```bash
# Tìm process
netstat -ano | findstr :8080

# Kill process
taskkill /PID <process_id> /F
```

### Maven build lỗi?
```bash
# Clean cache và build lại
mvn clean install -U
```

---

## 🎯 CÁCH 2: Deploy lên Tomcat Server

Nếu bạn đã có Tomcat cài sẵn:

```bash
# Build WAR
mvn clean package

# Copy WAR vào Tomcat
copy target\demo-batdongsan.war "C:\path\to\tomcat\webapps\"

# Start Tomcat
C:\path\to\tomcat\bin\startup.bat

# Mở browser
http://localhost:8080/demo-batdongsan
```

---

## 💡 Điểm khác biệt quan trọng

### Trước (Static):
- Chạy trực tiếp `index.html`
- Dùng `node_modules` cho dependencies
- Không có backend logic

### Sau (Maven):
- Chạy qua server (Tomcat)
- Dùng CDN cho dependencies (không cần npm)
- Có cấu trúc backend MVC
- Có thể kết nối database
- Có servlet để xử lý logic

---

## 📦 Dependencies đã được thêm

- ✅ Servlet API 4.0.1
- ✅ JSP API 2.3.3
- ✅ JSTL 1.2
- ✅ MySQL Connector 8.0.33
- ✅ Gson 2.10.1 (JSON processing)

---

## 🔄 Phát triển tiếp

Giờ bạn có thể:

1. **Thêm servlet mới** trong `controller/`
2. **Tạo model** trong `model/`
3. **Implement DAO** trong `dao/` để CRUD database
4. **Tạo JSP pages** trong `webapp/` cho dynamic content
5. **Thêm API endpoints** để frontend call

---

## 📚 Xem thêm

- `README.md` - Tài liệu chi tiết
- `SETUP_GUIDE.md` - Hướng dẫn đầy đủ
- `src/main/resources/database.sql` - Cấu trúc database

---

## ✨ Next Steps

### Ngay bây giờ:
1. Chạy `mvn tomcat7:run`
2. Mở http://localhost:8080/batdongsan
3. Test form đăng ký (call API: `/api/register`)

### Sau đó:
1. Setup MySQL database
2. Implement CRUD operations
3. Tạo admin panel
4. Thêm authentication

---

**Chúc bạn code vui vẻ! 🚀**
