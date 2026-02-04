# ✅ ĐÃ FIX LỖI 404 & RAILWAY CONFIG

## 🔧 NHỮNG GÌ MÌNH ĐÃ FIX:

### 1. ✅ Railway config (`railway.json`)
- Fix start command để bind đúng PORT từ Railway
- Đổi context path từ `/batdongsan` → `/` (root)

### 2. ✅ Maven config (`pom.xml`)
- Thêm properties: `maven.tomcat.port` và `maven.tomcat.path`
- Cho phép override từ Railway

### 3. ✅ Pushed to GitHub
- Code mới đã push lên: https://github.com/YueLouis/Web_BDS
- Railway sẽ tự động redeploy

---

## 🚀 BƯỚC TIẾP THEO (5 PHÚT)

### **BƯỚC 1: ADD MYSQL_PUBLIC_URL VARIABLE**

1. **Vào Railway dashboard:**
   - https://railway.app

2. **Click vào project của em** (có MySQL service + Web_BDS service)

3. **Click vào service "Web_BDS"** (không phải MySQL)

4. **Tab "Variables":**
   - Click **"+ New Variable"**
   - Click **"Add Reference"**
   - Select Service: **MySQL**
   - Select Variable: **MYSQL_PUBLIC_URL**
   - Click **Add**

5. **Railway sẽ tự động redeploy**

**Hoặc manual:** Click "Raw Editor" và paste:
```
MYSQL_PUBLIC_URL=mysql://root:sVYBwSxVKQDIXsmgSNtE1IWQlxXHmrzE@shinkansen.proxy.rlwy.net:55159/railway
```

---

### **BƯỚC 2: TRIGGER REDEPLOY (NẾU CHƯA TỰ ĐỘNG)**

1. Click vào **Web_BDS service**

2. Tab **"Deployments"**

3. Click **"Redeploy"** (3 chấm menu)

Hoặc:

4. Tab **"Settings"** → Scroll xuống → Click **"Redeploy"**

---

### **BƯỚC 3: ĐỢI BUILD XONG (2-3 PHÚT)**

1. Tab **"Deployments"** → Xem deployment đang chạy

2. Tab **"Logs"** → Xem build logs:
   ```
   [INFO] Building Demo Bat Dong San
   [INFO] Compiling 16 source files
   [INFO] BUILD SUCCESS
   Starting Tomcat...
   INFO: Server startup in [xxx] milliseconds
   ```

3. Đợi thấy: **✅ Deployment successful**

---

### **BƯỚC 4: TEST URL MỚI**

Sau khi deploy xong, test URL:

```
https://webbds-production.up.railway.app/
                                         ^
                                         Root path (không cần /batdongsan nữa)
```

**✅ Phải thấy:** Trang web bất động sản load được!

---

## 🧪 TEST API ENDPOINTS

### Test Login:
```bash
curl -X POST https://webbds-production.up.railway.app/api/login \
  -d "username=admin&password=password123&mode=secure"
```

**Kết quả mong đợi:**
```json
{
  "success": true,
  "message": "Login successful",
  "user": {
    "id": 1,
    "username": "admin",
    "role": "ADMIN"
  }
}
```

### Test Search:
```bash
curl "https://webbds-production.up.railway.app/api/listings/search?keyword=Quận 1&mode=secure"
```

### Test Home:
```bash
curl https://webbds-production.up.railway.app/
```

**Phải trả về HTML của trang chủ**

---

## 🔧 TROUBLESHOOTING

### Vẫn 404 sau khi redeploy:

**Check 1: Verify deployment**
- Railway → Web_BDS → Deployments
- Phải thấy deployment mới với commit "Fix Railway deployment..."

**Check 2: Verify environment variable**
- Railway → Web_BDS → Variables
- Phải có: `MYSQL_PUBLIC_URL`

**Check 3: Xem logs**
- Railway → Web_BDS → Logs
- Tìm lỗi:
  ```
  [ERROR] Failed to connect to database
  [ERROR] Port binding failed
  ```

**Fix:**
```bash
# Restart service
Railway → Settings → Restart
```

### Database connection error:

**Check logs:**
```
java.sql.SQLException: Access denied
```

**Fix:**
- Verify `MYSQL_PUBLIC_URL` đúng
- Check MySQL service đang running
- Test connection local:
  ```bash
  mysql -h shinkansen.proxy.rlwy.net -P 55159 -u root -p railway
  ```

### Build failed:

**Check logs:**
```
[ERROR] Failed to execute goal
```

**Fix:**
- Check `pom.xml` syntax
- Check Java version: phải có JDK 17
- Redeploy với logs verbose

---

## ✅ CHECKLIST HOÀN THÀNH

### Đã xong:
- [x] Fix railway.json với đúng start command
- [x] Fix pom.xml với properties
- [x] Push code lên GitHub
- [x] Railway database có 3 tables với data

### Cần làm:
- [ ] Add variable MYSQL_PUBLIC_URL vào Web_BDS service
- [ ] Đợi Railway redeploy (2-3 phút)
- [ ] Test URL: https://webbds-production.up.railway.app/
- [ ] Test API endpoints
- [ ] Share với team

---

## 📊 SO SÁNH TRƯỚC/SAU

### ❌ TRƯỚC (Lỗi):
```
URL: https://webbds-production.up.railway.app/batdongsan/
→ 404 Not Found

Variables: (rỗng)
Context path: /batdongsan
Railway không biết MySQL ở đâu
```

### ✅ SAU (Fix):
```
URL: https://webbds-production.up.railway.app/
→ ✅ Trang chủ load OK

Variables: MYSQL_PUBLIC_URL ✅
Context path: / (root)
Railway connect MySQL OK
```

---

## 🎯 URL SAU KHI FIX

### Production URLs:

```
Trang chủ:
https://webbds-production.up.railway.app/

API Login:
https://webbds-production.up.railway.app/api/login

API Search:
https://webbds-production.up.railway.app/api/listings/search

API Upload:
https://webbds-production.up.railway.app/api/upload

Admin SSRF:
https://webbds-production.up.railway.app/admin/fetch-image
```

**✅ Không cần `/batdongsan` nữa!**

---

## 🚀 NEXT STEPS

Sau khi fix xong:

1. **Test tất cả endpoints** (5 phút)
2. **Share URL với team** (1 phút)
3. **Phân công test OWASP** (4 người)
4. **Screenshot vulnerable/secure** (mỗi người)
5. **Viết báo cáo** (1-2 ngày)

---

## 📞 NẾU VẪN LỖI

**Check Railway dashboard:**
1. Project → Web_BDS service
2. Logs tab → Xem lỗi gì
3. Screenshot gửi mình

**Common logs to check:**
```
✅ Good:
- Server startup in [xxx] ms
- Database connection established
- Listening on port [Railway assigned]

❌ Bad:
- Failed to bind to port
- Connection refused
- ClassNotFoundException
```

---

**Giờ em vào Railway add variable `MYSQL_PUBLIC_URL` là xong!** 🎉

**Steps:**
1. Railway → Web_BDS service
2. Variables tab
3. Add Reference → MySQL → MYSQL_PUBLIC_URL
4. Đợi 2 phút
5. Test: https://webbds-production.up.railway.app/

Done! 🚀
