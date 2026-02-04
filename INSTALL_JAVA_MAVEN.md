# ⚠️ CẦN CÀI ĐẶT JDK VÀ MAVEN

## 🔴 Hiện tại máy của bạn CHƯA CÓ:
- ❌ Java JDK
- ❌ Apache Maven

## 📥 HƯỚNG DẪN CÀI ĐẶT CHI TIẾT

### Bước 1: Cài đặt Java JDK 11 (hoặc cao hơn)

#### Option 1: Oracle JDK (Recommended)
1. Download từ: https://www.oracle.com/java/technologies/javase/jdk11-archive-downloads.html
2. Chọn: **Windows x64 Installer** (file .exe)
3. Chạy installer và cài đặt (mặc định vào: C:\Program Files\Java\jdk-11.x.x)

#### Option 2: OpenJDK (Free)
1. Download từ: https://adoptium.net/
2. Chọn: **Version 11 (LTS)** hoặc **Version 17 (LTS)**
3. Platform: Windows x64
4. Download và cài đặt

#### Option 3: Dùng Chocolatey (Nếu có)
```powershell
choco install openjdk11
```

### Bước 2: Cài đặt Apache Maven

#### Option 1: Download trực tiếp (Recommended)
1. Download từ: https://maven.apache.org/download.cgi
2. Chọn: **Binary zip archive** (apache-maven-3.9.x-bin.zip)
3. Giải nén vào: C:\apache-maven-3.9.x

#### Option 2: Dùng Chocolatey
```powershell
choco install maven
```

### Bước 3: Cấu hình biến môi trường

#### 3.1 Thêm JAVA_HOME
1. Nhấn `Win + X` → chọn **System**
2. Click **Advanced system settings** (bên trái)
3. Click **Environment Variables**
4. Trong **System variables**, click **New**:
   - Variable name: `JAVA_HOME`
   - Variable value: `C:\Program Files\Java\jdk-11.x.x` (đường dẫn cài JDK)
5. Click **OK**

#### 3.2 Thêm MAVEN_HOME
1. Trong **System variables**, click **New**:
   - Variable name: `MAVEN_HOME`
   - Variable value: `C:\apache-maven-3.9.x` (đường dẫn giải nén Maven)
2. Click **OK**

#### 3.3 Update PATH
1. Trong **System variables**, tìm và chọn **Path**
2. Click **Edit**
3. Click **New** và thêm:
   - `%JAVA_HOME%\bin`
   - `%MAVEN_HOME%\bin`
4. Click **OK** → **OK** → **OK**

### Bước 4: Restart Terminal và kiểm tra

Đóng tất cả cửa sổ PowerShell/CMD, mở lại và chạy:

```powershell
java -version
javac -version
mvn -version
```

Bạn sẽ thấy output như:
```
java version "11.0.x"
javac 11.0.x
Apache Maven 3.9.x
```

---

## 🚀 SAU KHI CÀI ĐẶT XONG

### Chạy dự án:

```powershell
cd "D:\Học kì 6 2025-2026\An toàn Web WASE\demobatdongsan\demobatdongsan"

# Build project
mvn clean install

# Chạy server
mvn tomcat7:run
```

### Hoặc dùng run.bat:
```
Double click file: run.bat
```

### Mở browser:
```
http://localhost:8080/batdongsan
```

---

## 📹 VIDEO HƯỚNG DẪN (Nếu cần)

- **Cài Java**: https://www.youtube.com/results?search_query=cai+dat+java+jdk+windows
- **Cài Maven**: https://www.youtube.com/results?search_query=cai+dat+maven+windows
- **Set biến môi trường**: https://www.youtube.com/results?search_query=set+environment+variables+windows

---

## 🔧 GIẢI PHÁP NHANH (Nếu không muốn cài Maven)

### Sử dụng IDE có sẵn Maven:

#### IntelliJ IDEA (Recommended)
1. Download: https://www.jetbrains.com/idea/download/
2. Chọn **Community Edition** (Free)
3. Install
4. Open project → Chọn thư mục chứa pom.xml
5. IntelliJ sẽ tự động download Maven wrapper
6. Right-click pom.xml → Maven → Execute: `tomcat7:run`

#### Eclipse
1. Download: https://www.eclipse.org/downloads/
2. Chọn **Eclipse IDE for Enterprise Java and Web Developers**
3. Install
4. File → Import → Maven → Existing Maven Projects
5. Browse đến thư mục dự án
6. Right-click project → Run As → Maven build
7. Goals: `tomcat7:run`

---

## ⏱️ THỜI GIAN CÀI ĐẶT

- JDK: ~5 phút
- Maven: ~3 phút
- Cấu hình: ~2 phút
- **Tổng: ~10 phút**

---

## 💡 LƯU Ý QUAN TRỌNG

1. **Phải restart terminal** sau khi cài đặt
2. **Phải set đúng PATH** cho JAVA_HOME và MAVEN_HOME
3. **Dùng JDK**, không phải JRE
4. **Maven 3.6+** và **JDK 11+** để tránh lỗi

---

## 📞 NẾU GẶP VẤN ĐỀ

### Lỗi: "java is not recognized"
- JDK chưa cài hoặc PATH chưa đúng
- Check lại JAVA_HOME và PATH

### Lỗi: "mvn is not recognized"
- Maven chưa cài hoặc PATH chưa đúng
- Check lại MAVEN_HOME và PATH

### Lỗi: "JAVA_HOME not set"
- Chưa tạo biến môi trường JAVA_HOME
- Follow Bước 3.1 ở trên

---

## ✅ CHECKLIST

- [ ] Download JDK
- [ ] Install JDK
- [ ] Download Maven
- [ ] Extract Maven
- [ ] Set JAVA_HOME
- [ ] Set MAVEN_HOME
- [ ] Update PATH
- [ ] Restart terminal
- [ ] Test: java -version
- [ ] Test: mvn -version
- [ ] Build project: mvn clean install
- [ ] Run project: mvn tomcat7:run

---

**Sau khi cài đặt xong, hãy chạy lại lệnh để build và run dự án!**

**Good luck! 🚀**
