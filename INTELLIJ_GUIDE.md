# 🚀 HƯỚNG DẪN CHẠY WEB VỚI INTELLIJ IDEA

## ✅ YÊU CẦU
- ✅ JDK 17 (Em đã có)
- ✅ IntelliJ IDEA (Community hoặc Ultimate - cả 2 đều OK)

---

## 📥 BƯỚC 1: TẢI INTELLIJ IDEA (Nếu chưa có)

### Download IntelliJ IDEA:
🔗 **Link:** https://www.jetbrains.com/idea/download/

### Chọn phiên bản:

#### Option 1: **Community Edition** (FREE) ⭐ Đủ dùng
- ✅ Hoàn toàn miễn phí
- ✅ Hỗ trợ Java, Maven
- ✅ Hỗ trợ Tomcat
- ✅ Đủ cho dự án này

#### Option 2: **Ultimate Edition** (Trả phí)
- 💰 $149/năm (có trial 30 ngày)
- ✅ Tất cả tính năng của Community
- ✅ Thêm Spring, Jakarta EE, Database tools nâng cao
- 🎓 **FREE cho sinh viên** với email .edu

### Tải và cài:
1. Click **Download** (Community hoặc Ultimate)
2. Chạy file .exe
3. Install (Next → Next → Install)
4. ⏱️ Thời gian: ~2-3 phút

---

## 📂 BƯỚC 2: MỞ PROJECT TRONG INTELLIJ

### Sau khi cài IntelliJ:

1. **Mở IntelliJ IDEA**

2. Màn hình Welcome, chọn một trong hai:
   - **Open** (nếu thấy)
   - Hoặc **File** → **Open...**

3. **Điều hướng đến folder dự án:**
   ```
   D:\Học kì 6 2025-2026\An toàn Web WASE\demobatdongsan\demobatdongsan
   ```

4. **Chọn folder `demobatdongsan`** (folder chứa file `pom.xml`)

5. Click **OK**

6. IntelliJ sẽ hỏi:
   - ✅ **"Trust and Open Project"** → Click **Trust Project**

---

## ⚙️ BƯỚC 3: ĐỢI INTELLIJ SETUP (TỰ ĐỘNG)

IntelliJ sẽ tự động làm mọi thứ:

### 1️⃣ Nhận diện Maven Project
- IntelliJ tự động scan `pom.xml`
- Hiển thị popup: "Maven project needs to be imported"
- Click **Enable Auto-Import** hoặc **Import**

### 2️⃣ Download Dependencies (2-5 phút lần đầu)
IntelliJ tự động download:
- ✅ Servlet API
- ✅ JSP API
- ✅ MySQL Connector
- ✅ Gson
- ✅ Tomcat Maven Plugin
- ✅ Tất cả dependencies khác

**Quan sát progress:**
- Góc dưới bên phải có thanh progress
- Hoặc click vào icon 🔄 ở góc dưới để xem chi tiết

### 3️⃣ Build Project Structure
- IntelliJ tự động index code
- Tạo cấu trúc project tree

⏱️ **Tổng thời gian setup: 2-5 phút** (lần đầu tiên)

---

## 🚀 BƯỚC 4: CHẠY PROJECT

### Cách 1: Run với Maven Goal (Dễ nhất) ⭐⭐⭐

#### 4.1. Mở Maven Tool Window
- Click tab **Maven** ở bên phải màn hình
- Hoặc: **View** → **Tool Windows** → **Maven**

#### 4.2. Chạy Tomcat
Trong Maven window:
```
📁 demo-batdongsan
  └── 📁 Plugins
       └── 📁 tomcat7
            └── ▶️ tomcat7:run
```

**Double-click vào `tomcat7:run`** 

Hoặc:
- Right-click `tomcat7:run` → **Run Maven Build**

#### 4.3. Đợi Server Start
Trong tab **Run** (góc dưới), em sẽ thấy:
```
[INFO] Running war on http://localhost:8080/batdongsan
[INFO] Starting Tomcat ...
```

✅ **Thành công!** Server đang chạy!

---

### Cách 2: Run từ pom.xml

1. Mở file `pom.xml` trong project
2. **Right-click** vào file
3. Chọn **Maven** → **Run Maven Goal...**
4. Nhập: `tomcat7:run`
5. Click **Execute**

---

### Cách 3: Run Configuration (Advanced)

#### Tạo Run Configuration:
1. **Run** → **Edit Configurations...**
2. Click **+** (Add New Configuration)
3. Chọn **Maven**
4. **Name:** `Run Tomcat`
5. **Command line:** `tomcat7:run`
6. **Working directory:** `$ProjectFileDir$`
7. Click **OK**

#### Chạy:
- Click nút ▶️ **Run** (hoặc **Shift+F10**)
- Hoặc từ menu: **Run** → **Run 'Run Tomcat'**

---

## 🌐 BƯỚC 5: MỞ BROWSER

Sau khi thấy message:
```
[INFO] Running war on http://localhost:8080/batdongsan
```

### Mở browser và truy cập:
```
http://localhost:8080/batdongsan
```

IntelliJ cũng có thể tự động mở browser!

---

## 🎯 CẤU TRÚC PROJECT TRONG INTELLIJ

```
📁 demo-batdongsan
 ├── 📁 .idea (IntelliJ settings)
 ├── 📁 src
 │    ├── 📁 main
 │    │    ├── 📁 java
 │    │    │    └── 📁 com.batdongsan
 │    │    │         ├── 📁 controller
 │    │    │         │    ├── HomeServlet.java
 │    │    │         │    └── RegisterServlet.java
 │    │    │         ├── 📁 dao
 │    │    │         │    └── DatabaseConnection.java
 │    │    │         ├── 📁 model
 │    │    │         │    ├── Customer.java
 │    │    │         │    └── Property.java
 │    │    │         ├── 📁 service
 │    │    │         └── 📁 util
 │    │    │              └── ConfigUtil.java
 │    │    ├── 📁 resources
 │    │    │    ├── database.sql
 │    │    │    └── application.properties
 │    │    └── 📁 webapp
 │    │         ├── 📁 WEB-INF
 │    │         │    └── web.xml
 │    │         ├── 📁 css
 │    │         ├── 📁 js
 │    │         ├── 📁 images
 │    │         ├── 📁 font
 │    │         └── index.html
 │    └── 📁 test
 ├── 📁 target (build output)
 └── 📄 pom.xml
```

---

## ⌨️ KEYBOARD SHORTCUTS HỮU ÍCH

| Shortcut | Action |
|----------|--------|
| **Shift+F10** | Run |
| **Shift+F9** | Debug |
| **Ctrl+F9** | Build Project |
| **Ctrl+Shift+F10** | Run context configuration |
| **Alt+Shift+F10** | Select configuration and run |
| **Ctrl+S** | Save All |
| **Ctrl+Space** | Code Completion |
| **Ctrl+Alt+L** | Format Code |
| **Ctrl+/** | Comment Line |
| **Shift+F6** | Rename |
| **Ctrl+Alt+O** | Optimize Imports |
| **Alt+Insert** | Generate Code |
| **Ctrl+N** | Find Class |
| **Ctrl+Shift+N** | Find File |
| **Ctrl+E** | Recent Files |

---

## 🔥 TÍNH NĂNG MẠNH CỦA INTELLIJ

### 1. Auto-complete thông minh
- Gõ code → **Ctrl+Space** → Chọn suggestion
- IntelliJ học cách em code và gợi ý thông minh

### 2. Live Templates
- Gõ `psvm` → Tab → Tạo `public static void main`
- Gõ `sout` → Tab → Tạo `System.out.println()`
- Gõ `fori` → Tab → Tạo for loop

### 3. Refactoring mạnh
- **Shift+F6** để rename biến/class (tự động update tất cả)
- **Ctrl+Alt+M** để extract method
- **Ctrl+Alt+V** để extract variable

### 4. Debugging tốt
- Click vào line number để đặt breakpoint
- **Shift+F9** để debug
- **F8** để step over, **F7** để step into

### 5. Git Integration
- **VCS** menu hoặc **Git** menu
- Commit, Push, Pull ngay trong IDE

### 6. Database Tools (Ultimate only, nhưng có workaround)
- Kết nối MySQL
- Run SQL queries
- Browse tables

---

## 🐛 TROUBLESHOOTING

### ❌ Lỗi: "JDK not configured"

**Giải pháp:**
1. **File** → **Project Structure** (Ctrl+Alt+Shift+S)
2. **Project Settings** → **Project**
3. **SDK:** Click **Add SDK** → **Download JDK...**
4. Chọn **Version 17** → **Vendor: Eclipse Temurin** (hoặc Oracle)
5. Download và Apply
6. **Language level:** 17
7. Click **OK**

---

### ❌ Lỗi: "Cannot resolve symbol" (dependencies đỏ)

**Giải pháp:**
1. Click vào tab **Maven** (bên phải)
2. Click icon 🔄 **Reload All Maven Projects**
3. Đợi download xong
4. Nếu vẫn lỗi: **File** → **Invalidate Caches** → **Invalidate and Restart**

---

### ❌ Lỗi: "Port 8080 already in use"

**Giải pháp 1:** Kill process
```powershell
netstat -ano | findstr :8080
taskkill /PID <process_id> /F
```

**Giải pháp 2:** Đổi port trong `pom.xml`
```xml
<configuration>
    <port>8081</port>  <!-- Đổi port -->
    <path>/batdongsan</path>
</configuration>
```

---

### ❌ Lỗi: Maven build failed

**Giải pháp:**
1. Tab **Maven** → Click 🧹 **Clean** (icon bên trái)
2. Sau đó click **Install** (hoặc **Verify**)
3. Nếu vẫn lỗi: Delete folder `.m2/repository` trong `C:\Users\<username>`
4. Reload Maven project

---

### ❌ CSS/JS không load

**Giải pháp:**
1. Check context path: http://localhost:8080/**batdongsan**/
2. View page source và kiểm tra đường dẫn files
3. Hard refresh: **Ctrl+Shift+R** hoặc **Ctrl+F5**

---

## 💡 TIPS & TRICKS

### 1. Live Reload (Không cần restart server)
- **Run** → **Edit Configurations...**
- Chọn configuration Maven tomcat7:run
- **Before launch** → Add **Build Project**
- Mỗi lần save, project tự build lại

### 2. Multiple Cursor
- **Alt+Click** để thêm cursor
- Hoặc **Alt+J** để select từng occurrence

### 3. Quick Fix
- Khi có lỗi (đỏ), nhấn **Alt+Enter** để xem gợi ý sửa

### 4. Navigate Anywhere
- **Double Shift** → Gõ tên file/class/method → Enter

### 5. Terminal Built-in
- **Alt+F12** để mở Terminal
- Chạy Maven commands: `mvn clean install`

### 6. Postman Alternative
- **Tools** → **HTTP Client** (Ultimate only)
- Hoặc dùng extension để test API

---

## 🎓 WORKFLOW LÀM VIỆC VỚI INTELLIJ

```
1. Mở IntelliJ
   ↓
2. Open → Chọn folder dự án
   ↓
3. Trust Project
   ↓
4. Đợi Maven download dependencies (2-5 phút lần đầu)
   ↓
5. Tab Maven → Plugins → tomcat7 → tomcat7:run (double-click)
   ↓
6. Đợi server start
   ↓
7. Mở browser: http://localhost:8080/batdongsan
   ↓
8. Code → Save → IntelliJ tự compile
   ↓
9. Refresh browser để xem thay đổi
```

---

## 🔧 CẤU HÌNH TỐI ƯU

### Enable Auto-Import:
1. **File** → **Settings** (Ctrl+Alt+S)
2. **Editor** → **General** → **Auto Import**
3. ✅ Check: **Add unambiguous imports on the fly**
4. ✅ Check: **Optimize imports on the fly**

### Format on Save:
1. **Settings** → **Tools** → **Actions on Save**
2. ✅ Check: **Reformat code**
3. ✅ Check: **Optimize imports**

### Maven Settings:
1. **Settings** → **Build, Execution, Deployment** → **Build Tools** → **Maven**
2. **Automatically download:** 
   - ✅ Sources
   - ✅ Documentation

---

## 📊 SO SÁNH: INTELLIJ vs NETBEANS

| Tính năng | IntelliJ | NetBeans |
|-----------|----------|----------|
| **Tốc độ** | ⭐⭐⭐⭐⭐ Rất nhanh | ⭐⭐⭐ Trung bình |
| **Auto-complete** | ⭐⭐⭐⭐⭐ Thông minh | ⭐⭐⭐ OK |
| **Refactoring** | ⭐⭐⭐⭐⭐ Mạnh | ⭐⭐⭐ OK |
| **Git Integration** | ⭐⭐⭐⭐⭐ Xuất sắc | ⭐⭐⭐ Tốt |
| **Maven Support** | ⭐⭐⭐⭐⭐ Tuyệt vời | ⭐⭐⭐⭐ Tốt |
| **UI/UX** | ⭐⭐⭐⭐⭐ Đẹp, hiện đại | ⭐⭐⭐ Cũ hơn |
| **Cài đặt** | ⭐⭐⭐⭐⭐ Nhanh (2-3 phút) | ⭐⭐⭐ Lâu hơn |
| **Plugins** | ⭐⭐⭐⭐⭐ Rất nhiều | ⭐⭐⭐ Ít hơn |

**🏆 KẾT LUẬN:** IntelliJ IDEA tốt hơn cho dự án này!

---

## 🎯 5 BƯỚC ĐƠN GIẢN - TÓM TẮT

### 1️⃣ Tải IntelliJ IDEA Community (FREE)
```
https://www.jetbrains.com/idea/download/
```

### 2️⃣ Mở IntelliJ → Open Project
```
D:\Học kì 6 2025-2026\An toàn Web WASE\demobatdongsan\demobatdongsan
```

### 3️⃣ Trust Project → Đợi Maven download (2-5 phút)

### 4️⃣ Tab Maven → tomcat7 → tomcat7:run (double-click)

### 5️⃣ Mở browser
```
http://localhost:8080/batdongsan
```

**XONG! 🎉**

---

## ✅ CHECKLIST

- [ ] Download IntelliJ IDEA Community
- [ ] Cài đặt IntelliJ (2-3 phút)
- [ ] Mở IntelliJ
- [ ] Open Project → Chọn folder dự án
- [ ] Trust Project
- [ ] Enable Auto-Import (popup)
- [ ] Đợi dependencies download xong
- [ ] Check tab Maven có đầy đủ plugins
- [ ] Double-click: Maven → Plugins → tomcat7 → tomcat7:run
- [ ] Đợi server start (xem tab Run)
- [ ] Mở browser: http://localhost:8080/batdongsan
- [ ] Test form đăng ký
- [ ] Check CSS/JS load OK

---

## 🎬 VIDEO HƯỚNG DẪN (Nếu cần)

Tìm trên YouTube:
- "IntelliJ IDEA Maven project tutorial"
- "IntelliJ IDEA Java web application"
- "How to run Maven project in IntelliJ"

---

## 🚀 SAU KHI CHẠY THÀNH CÔNG

Em có thể:

### 1. Code Java Servlet
- Edit trong `src/main/java/com/batdongsan/controller/`
- IntelliJ có auto-complete cực tốt

### 2. Edit Frontend
- HTML: `src/main/webapp/index.html`
- CSS: `src/main/webapp/css/`
- JS: `src/main/webapp/js/`

### 3. Database
- Setup MySQL connection
- Run SQL scripts
- Implement DAO classes

### 4. Test API
- Dùng IntelliJ HTTP Client
- Hoặc Postman/Thunder Client

### 5. Git
- **VCS** → **Enable Version Control**
- Commit, Push, Pull ngay trong IDE

---

## 🎓 KHUYẾN NGHỊ

**IntelliJ IDEA là IDE tốt nhất cho:**
- ✅ Java development
- ✅ Maven projects
- ✅ Web applications
- ✅ Spring/Spring Boot (sau này)
- ✅ Học môn An toàn Web WASE

**Lợi ích:**
- 🚀 Nhanh hơn NetBeans rất nhiều
- 💡 Auto-complete thông minh hơn
- 🔧 Refactoring mạnh mẽ hơn
- 🎨 UI đẹp, hiện đại
- 🔌 Plugins phong phú
- 🆓 Community Edition FREE

---

## 📞 NẾU GẶP VẤN ĐỀ

1. **Check tab "Problems"** (Alt+6) để xem lỗi
2. **Check tab "Run"** để xem server logs
3. **Reload Maven Projects** (icon 🔄 trong Maven tab)
4. **Invalidate Caches** (File → Invalidate Caches → Restart)
5. **Check JDK config** (File → Project Structure)

---

**EM CHỌN INTELLIJ LÀ ĐÚNG! 🎯**

**Nhanh hơn, mạnh hơn, đẹp hơn NetBeans!** 

**Giờ tải về và chạy thôi! 🚀**

---

## ⏱️ TỔNG THỜI GIAN

- Tải IntelliJ: ~1 phút (file ~500MB)
- Cài đặt: ~2 phút
- Mở project: ~30 giây
- Download dependencies: ~2-5 phút (lần đầu)
- **TỔNG: ~5-8 phút** → Nhanh hơn NetBeans rất nhiều!

---

**🎉 READY TO CODE! LET'S GO! 🚀**
