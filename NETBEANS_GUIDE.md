# 🚀 HƯỚNG DẪN MỞ VÀ CHẠY PROJECT TRONG NETBEANS

## ✅ YÊU CẦU
- ✅ JDK 17 (Em đã có)
- ✅ NetBeans IDE (Em đã có)
- ✅ Apache Tomcat (NetBeans thường có sẵn)

---

## 📂 BƯỚC 1: MỞ PROJECT TRONG NETBEANS

### Cách 1: Open Project (Khuyến nghị)
1. Mở **NetBeans IDE**
2. Click menu: **File** → **Open Project...**
3. Điều hướng đến thư mục:
   ```
   D:\Học kì 6 2025-2026\An toàn Web WASE\demobatdongsan\demobatdongsan
   ```
4. Chọn folder `demobatdongsan` (NetBeans sẽ nhận diện icon Maven ⚙️)
5. Click **Open Project**

### Cách 2: Import Maven Project
1. Menu: **File** → **Open Project...**
2. Chọn folder chứa file `pom.xml`
3. NetBeans tự động nhận diện Maven project

---

## ⚙️ BƯỚC 2: ĐỢI NETBEANS SETUP

Sau khi mở project, NetBeans sẽ tự động:

1. **Scan project** (loading bar ở góc phải dưới)
2. **Download dependencies** từ Maven Central:
   - Servlet API
   - JSP API  
   - MySQL Connector
   - Gson
   - Và các thư viện khác
3. **Build project structure**

⏱️ **Lần đầu tiên có thể mất 2-5 phút** để download tất cả dependencies.

💡 **Quan sát:** 
- Góc phải dưới có thanh progress bar
- Tab "Output" hiển thị quá trình download

---

## 🔧 BƯỚC 3: CẤU HÌNH TOMCAT SERVER (Nếu chưa có)

### Kiểm tra Tomcat:
1. Menu: **Tools** → **Servers**
2. Xem có **Apache Tomcat** trong danh sách không?

### Nếu chưa có Tomcat:

#### Option A: Add Tomcat có sẵn trong NetBeans
1. **Tools** → **Servers** → **Add Server...**
2. Chọn **Apache Tomcat or TomEE**
3. Next → Browse đến folder Tomcat (thường trong NetBeans install folder)
4. Finish

#### Option B: Download Tomcat mới
1. Download: https://tomcat.apache.org/download-90.cgi
2. Chọn: **Windows Service Installer** (.exe) hoặc **zip**
3. Install hoặc giải nén
4. Trong NetBeans: **Tools** → **Servers** → **Add Server...**
5. Browse đến folder Tomcat vừa cài
6. Finish

---

## 🚀 BƯỚC 4: CHẠY PROJECT

### Cách 1: Run với Tomcat Server (Khuyến nghị)

1. **Right-click** vào project `demo-batdongsan` trong tab **Projects**
2. Chọn **Properties**
3. Trong **Categories**, chọn **Run**
4. **Server**: Chọn Apache Tomcat
5. **Context Path**: Để `/demo-batdongsan` hoặc đổi thành `/batdongsan`
6. Click **OK**

7. **Right-click** vào project
8. Chọn **Run** (hoặc nhấn **F6**)

### Cách 2: Run với Maven Goals

1. **Right-click** vào project
2. Chọn **Build with Dependencies** (Clean & Build)
3. Đợi build xong
4. Mở tab **Navigator** hoặc **Files**
5. Right-click `pom.xml`
6. Chọn **Run Maven** → **Goals...**
7. Nhập: `tomcat7:run`
8. Click **Execute**

### Cách 3: Dùng Maven Projects Tab

1. Mở tab **Services** (View → Services nếu không thấy)
2. Hoặc Window → Services
3. Trong project tree, tìm **Maven**
4. Expand: `demo-batdongsan` → `Plugins` → `tomcat7`
5. Right-click `tomcat7:run` → Execute

---

## 🌐 BƯỚC 5: MỞ BROWSER

Sau khi server start thành công, mở browser:

```
http://localhost:8080/demo-batdongsan
```

Hoặc nếu em đổi context path:
```
http://localhost:8080/batdongsan
```

NetBeans có thể tự động mở browser!

---

## 📊 KIỂM TRA OUTPUT

Trong tab **Output** của NetBeans, em sẽ thấy:

```
[INFO] Scanning for projects...
[INFO] Building Demo Bat Dong San 1.0-SNAPSHOT
[INFO] 
[INFO] --- maven-compiler-plugin:3.11.0:compile ---
[INFO] Changes detected - recompiling the module!
[INFO] Compiling X source files to target/classes
[INFO] 
[INFO] --- tomcat7-maven-plugin:2.2:run ---
[INFO] Running war on http://localhost:8080/batdongsan
[INFO] Using existing Tomcat server configuration at ...
[INFO] Starting Tomcat ...
```

✅ **Thành công khi thấy:** "Running war on http://localhost:8080/..."

---

## 🐛 TROUBLESHOOTING

### Lỗi: "Cannot find Java 1.8 or higher"
**Giải pháp:**
1. **Tools** → **Java Platforms**
2. Click **Add Platform...**
3. Browse đến JDK 17 installation folder
4. Add JDK
5. Right-click project → **Properties** → **Sources**
6. **Source/Binary Format**: Chọn JDK 17

---

### Lỗi: "Port 8080 already in use"
**Giải pháp:**
1. Tìm process đang dùng port 8080:
   ```powershell
   netstat -ano | findstr :8080
   taskkill /PID <process_id> /F
   ```
2. Hoặc đổi port trong `pom.xml` (trong tomcat7-maven-plugin config)

---

### Lỗi: "Project build error: Non-resolvable parent POM"
**Giải pháp:**
1. Right-click project → **Clean**
2. Right-click project → **Build with Dependencies**
3. Nếu vẫn lỗi: Delete `C:\Users\<username>\.m2\repository`
4. Build lại

---

### Dependencies không download
**Giải pháp:**
1. Right-click project → **Clean and Build**
2. Hoặc: Right-click `Dependencies` → **Download**
3. Check internet connection

---

### CSS/JS không load
**Giải pháp:**
1. Check context path: http://localhost:8080/**context-path**/
2. View page source và xem đường dẫn CSS/JS
3. Đảm bảo files nằm trong `src/main/webapp/`

---

## 🔥 HOT RELOAD / AUTO RELOAD

### Enable Auto Compile:
1. **Tools** → **Options** → **Miscellaneous** → **Maven**
2. Check: ☑️ **Reuse output directories for NetBeans build**
3. Apply

### Hot Deploy (Tomcat):
Mỗi khi sửa file:
1. Save file (Ctrl+S)
2. Right-click project → **Clean and Build**
3. Server sẽ tự reload

---

## 📁 CẤU TRÚC PROJECT TRONG NETBEANS

```
📁 demo-batdongsan (Maven Project)
 ├── 📁 Source Packages
 │    └── 📁 com.batdongsan
 │         ├── 📁 controller    (Servlets)
 │         ├── 📁 model         (POJOs)
 │         ├── 📁 dao           (Database)
 │         ├── 📁 service       (Business Logic)
 │         └── 📁 util          (Utilities)
 ├── 📁 Dependencies            (Maven libs)
 ├── 📁 Test Packages
 ├── 📁 Web Pages
 │    ├── 📁 WEB-INF
 │    │    └── web.xml
 │    ├── 📁 css
 │    ├── 📁 js
 │    ├── 📁 images
 │    ├── 📁 font
 │    └── index.html
 ├── 📁 Other Sources
 │    └── 📁 src/main/resources
 │         ├── database.sql
 │         └── application.properties
 └── 📄 Project Files
      └── pom.xml
```

---

## 🎯 SHORTCUTS HỮU ÍCH

| Shortcut | Action |
|----------|--------|
| **F6** | Run Project |
| **Shift+F6** | Debug Project |
| **F11** | Build Project |
| **Shift+F11** | Clean & Build |
| **Ctrl+F5** | Run File |
| **Ctrl+S** | Save |
| **Ctrl+Shift+I** | Fix Imports |
| **Alt+Insert** | Generate Code |
| **Ctrl+Space** | Code Completion |

---

## 📝 WORKFLOW LÀM VIỆC VỚI NETBEANS

### 1. Mở project (1 lần duy nhất)
### 2. Đợi dependencies download
### 3. Cấu hình Tomcat server
### 4. Run project (F6)
### 5. Code:
   - Sửa Java files trong `Source Packages`
   - Sửa HTML/CSS/JS trong `Web Pages`
   - Sửa config trong `pom.xml` hoặc `web.xml`
### 6. Save → Clean & Build → Run lại
### 7. Test trong browser

---

## 💡 TIPS

1. **Auto-complete:** NetBeans có auto-complete rất tốt. Gõ code và nhấn **Ctrl+Space**

2. **Generate code:** Nhấn **Alt+Insert** để tạo getter/setter, constructor, etc.

3. **Fix imports:** **Ctrl+Shift+I** để tự động import classes

4. **Refactor:** Right-click → Refactor → Rename/Move/etc.

5. **Database:** NetBeans có tool connect database built-in:
   - **Services** → **Databases** → **New Connection**

6. **Git:** NetBeans có Git integration:
   - **Team** menu để commit, push, pull

---

## 🎓 DATABASE SETUP (Optional)

### Trong NetBeans:
1. Mở tab **Services**
2. Right-click **Databases** → **New Connection...**
3. Driver: **MySQL**
4. Host: `localhost:3306`
5. Database: `batdongsan_db`
6. Username: `root`
7. Password: (em điền password MySQL)
8. Test Connection → OK

### Import SQL:
1. Right-click connection → **Connect**
2. Right-click connection → **Execute Command...**
3. Load file: `src/main/resources/database.sql`
4. Run (Ctrl+Shift+E)

---

## 🚀 TÓM TẮT - 5 BƯỚC ĐƠN GIẢN

1. **Mở NetBeans** → File → Open Project
2. **Chọn folder** chứa `pom.xml`
3. **Đợi** NetBeans download dependencies (2-5 phút)
4. **Right-click project** → Run (F6)
5. **Mở browser:** http://localhost:8080/demo-batdongsan

---

## ✅ CHECKLIST

- [ ] Mở NetBeans
- [ ] Open project từ folder dự án
- [ ] Đợi dependencies download xong
- [ ] Cấu hình Tomcat (nếu cần)
- [ ] Set JDK 17 trong project properties
- [ ] Build project (Shift+F11)
- [ ] Run project (F6)
- [ ] Mở browser và test

---

## 📞 NẾU VẪN GẶP LỖI

1. Check tab **Output** để xem lỗi chi tiết
2. Check tab **Services** → **Servers** → Tomcat có chạy không
3. Restart NetBeans
4. Clean & Build lại project
5. Delete `.m2` folder và build lại

---

**Chúc em chạy thành công! 🎉**

**Sau khi project chạy, em có thể bắt đầu code luôn!** 💻
