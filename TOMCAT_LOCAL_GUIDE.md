# 🚀 CHẠY VỚI TOMCAT 10 LOCAL

> Em đã cài Tomcat 10.1.44, mình sẽ hướng dẫn deploy WAR file vào Tomcat này

## 📍 Tomcat Location
```
C:\users\phttr\apache-tomcat-10.1.44-windows-x64
```

---

## CÁCH 1: BUILD WAR VÀ DEPLOY VÀO TOMCAT (KHUYÊN DÙNG)

### Bước 1: Build WAR file

```bash
cd "D:\Học kì 6 2025-2026\An toàn Web WASE\demobatdongsan\demobatdongsan"
mvn clean package
```

Kết quả: `target/demo-batdongsan.war`

### Bước 2: Copy WAR vào Tomcat

```bash
copy target\demo-batdongsan.war C:\users\phttr\apache-tomcat-10.1.44-windows-x64\webapps\
```

### Bước 3: Start Tomcat

```bash
C:\users\phttr\apache-tomcat-10.1.44-windows-x64\bin\startup.bat
```

### Bước 4: Truy cập

```
http://localhost:8080/demo-batdongsan/
```

### Bước 5: Stop Tomcat (khi xong)

```bash
C:\users\phttr\apache-tomcat-10.1.44-windows-x64\bin\shutdown.bat
```

---

## CÁCH 2: CHẠY TRỰC TIẾP VỚI MAVEN (ĐƠN GIẢN HƠN)

```bash
cd "D:\Học kì 6 2025-2026\An toàn Web WASE\demobatdongsan\demobatdongsan"
mvn tomcat7:run
```

Truy cập: `http://localhost:8080/batdongsan/`

---

## 🔧 TROUBLESHOOTING

### Lỗi "Port 8080 already in use"

**Cách 1: Tắt process đang dùng port 8080**
```powershell
# Tìm process
netstat -ano | findstr :8080

# Kill process (thay PID bằng số tìm được)
taskkill /PID <PID> /F
```

**Cách 2: Đổi port Tomcat**

Edit `C:\users\phttr\apache-tomcat-10.1.44-windows-x64\conf\server.xml`:
```xml
<Connector port="8081" protocol="HTTP/1.1"
           connectionTimeout="20000"
           redirectPort="8443" />
```

Truy cập: `http://localhost:8081/demo-batdongsan/`

### Lỗi "ClassNotFoundException"

**Cause:** Tomcat 10 dùng Jakarta EE (javax.* → jakarta.*)

**Fix:** Project đã config đúng với Tomcat 7/10, nên không gặp lỗi này. Nếu vẫn lỗi:

1. Check `pom.xml` có dependency:
```xml
<dependency>
    <groupId>javax.servlet</groupId>
    <artifactId>javax.servlet-api</artifactId>
    <version>4.0.1</version>
    <scope>provided</scope>
</dependency>
```

2. Rebuild:
```bash
mvn clean package
```

### Tomcat không start

**Check logs:**
```
C:\users\phttr\apache-tomcat-10.1.44-windows-x64\logs\catalina.out
```

**Common issues:**
- Java không đúng version (cần JDK 11+)
- Port conflict
- Permission denied

---

## 📊 SO SÁNH 2 CÁCH

| Feature | Maven (tomcat7:run) | Tomcat 10 Local |
|---------|---------------------|-----------------|
| Setup | Dễ | Phức tạp hơn |
| URL | `/batdongsan` | `/demo-batdongsan` |
| Hot reload | ✅ Yes | ❌ No (cần redeploy) |
| Production-like | ❌ No | ✅ Yes |
| Debug | ✅ Easy | ⚠️ Medium |

**Khuyên dùng Maven cho development, Tomcat local để test production!**

---

## 🎯 WORKFLOW LÀM VIỆC

### Development:
```bash
# Edit code
mvn compile
mvn tomcat7:run
# Test: http://localhost:8080/batdongsan/
```

### Testing with Tomcat 10:
```bash
mvn clean package
copy target\demo-batdongsan.war C:\users\phttr\apache-tomcat-10.1.44-windows-x64\webapps\
C:\users\phttr\apache-tomcat-10.1.44-windows-x64\bin\startup.bat
# Test: http://localhost:8080/demo-batdongsan/
```

### Deploy to Railway:
```bash
git add .
git commit -m "Update feature X"
git push origin main
# Railway auto deploy
```

---

## ✅ CHECKLIST TOMCAT LOCAL

- [ ] Tomcat đã cài: `C:\users\phttr\apache-tomcat-10.1.44-windows-x64`
- [ ] Java JDK 17 installed
- [ ] Maven installed
- [ ] Build WAR: `mvn clean package`
- [ ] Copy WAR vào `webapps/`
- [ ] Start Tomcat: `startup.bat`
- [ ] Test: `http://localhost:8080/demo-batdongsan/`
- [ ] Test API endpoints
- [ ] Stop Tomcat: `shutdown.bat`

---

## 🚀 QUICK START

```powershell
# Build + Deploy + Start trong 1 command
cd "D:\Học kì 6 2025-2026\An toàn Web WASE\demobatdongsan\demobatdongsan"
mvn clean package ; `
copy target\demo-batdongsan.war C:\users\phttr\apache-tomcat-10.1.44-windows-x64\webapps\ ; `
C:\users\phttr\apache-tomcat-10.1.44-windows-x64\bin\startup.bat
```

Đợi 10 giây → Mở: `http://localhost:8080/demo-batdongsan/`

---

**DONE! Em có 3 cách chạy project:**
1. ✅ Maven tomcat7:run (development)
2. ✅ Tomcat 10 local (testing)
3. ✅ Railway (production)

Chọn cái nào cũng OK! 🎉
