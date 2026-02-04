# 🚀 HƯỚNG DẪN DEPLOY LÊN RAILWAY - ĐÃ CÓ MYSQL

> Em đã tạo MySQL trên Railway rồi, giờ chỉ cần deploy code và import database!

## ✅ Thông tin MySQL Railway của em

```bash
MYSQL_DATABASE=railway
MYSQL_PUBLIC_URL=mysql://root:sVYBwSxVKQDIXsmgSNtE1IWQlxXHmrzE@shinkansen.proxy.rlwy.net:55159/railway
MYSQL_ROOT_PASSWORD=sVYBwSxVKQDIXsmgSNtE1IWQlxXHmrzE
MYSQLHOST=mysql.railway.internal
MYSQLPORT=3306
MYSQLUSER=root
```

**Connection String:**
```
Host: shinkansen.proxy.rlwy.net
Port: 55159
Database: railway
User: root
Password: sVYBwSxVKQDIXsmgSNtE1IWQlxXHmrzE
```

---

## 📋 BƯỚC 1: IMPORT DATABASE VÀO RAILWAY MYSQL

### Cách 1: Dùng MySQL Workbench (Khuyên dùng)

1. **Tạo connection mới trong MySQL Workbench:**
   - Connection Name: `Railway - Web BDS`
   - Hostname: `shinkansen.proxy.rlwy.net`
   - Port: `55159`
   - Username: `root`
   - Password: `sVYBwSxVKQDIXsmgSNtE1IWQlxXHmrzE`
   - Default Schema: `railway`

2. **Test Connection** → Click OK

3. **Import database:**
   - File → Run SQL Script
   - Chọn file: `setup_database.sql`
   - Click Run
   - Đợi xong!

### Cách 2: Dùng Command Line

```bash
mysql -h shinkansen.proxy.rlwy.net -P 55159 -u root -p railway < setup_database.sql
# Nhập password khi được hỏi: sVYBwSxVKQDIXsmgSNtE1IWQlxXHmrzE
```

### Verify database đã import:

```sql
USE railway;

-- Check tables
SHOW TABLES;

-- Check users
SELECT id, username, role FROM users;

-- Check listings
SELECT id, title, owner_id FROM listings;
```

Phải thấy:
- ✅ Table `users` (3 records)
- ✅ Table `listings` (4 records)
- ✅ Table `customers` (3 records)

---

## 🚀 BƯỚC 2: DEPLOY CODE LÊN RAILWAY

### 2.1. Tạo Railway Project

1. Vào https://railway.app
2. Login bằng GitHub
3. Click **"New Project"**
4. Chọn **"Deploy from GitHub repo"**
5. Chọn repo: **`YueLouis/Web_BDS`**
6. Railway sẽ auto detect Maven và bắt đầu build

### 2.2. Link MySQL service vào Web service

1. Trong Railway dashboard, click vào **Web service** (demo-batdongsan)
2. Tab **"Variables"**
3. Click **"+ New Variable"** → **"Add Reference"**
4. Chọn MySQL service → Chọn variable: **`MYSQL_PUBLIC_URL`**
5. Railway sẽ tự động add biến `MYSQL_PUBLIC_URL` vào web service

**Hoặc add manual:**
```
MYSQL_PUBLIC_URL=mysql://root:sVYBwSxVKQDIXsmgSNtE1IWQlxXHmrzE@shinkansen.proxy.rlwy.net:55159/railway
```

### 2.3. Deploy!

- Railway sẽ tự động build và deploy
- Đợi 2-3 phút
- Check logs: Railway dashboard → Service → "Logs"

---

## 🌐 BƯỚC 3: LẤY URL PUBLIC

1. Click vào **Web service** (demo-batdongsan)
2. Tab **"Settings"**
3. Scroll xuống **"Networking"**
4. Click **"Generate Domain"**
5. Railway sẽ tạo URL dạng: `https://web-bds-production.up.railway.app`

---

## 🧪 BƯỚC 4: TEST TRÊN RAILWAY

### Test trang chủ:
```
https://your-app.up.railway.app/batdongsan/
```

### Test API Login (A03 - SQLi):
```bash
curl -X POST https://your-app.up.railway.app/batdongsan/api/login \
  -d "username=admin&password=password123&mode=secure"
```

### Test Search (A03):
```bash
curl "https://your-app.up.railway.app/batdongsan/api/listings/search?keyword=Quận 1&mode=secure"
```

### Test SSRF (A10):
```bash
curl -X POST "https://your-app.up.railway.app/batdongsan/admin/fetch-image?url=http://images.unsplash.com/test.jpg&mode=secure"
```

---

## 👥 BƯỚC 5: SHARE VỚI TEAM

### Invite team members vào Railway:

1. Railway dashboard → Project Settings
2. Tab **"Members"**
3. Click **"Invite Member"**
4. Nhập email của 3 bạn còn lại
5. Họ sẽ nhận email invite

### Share GitHub repo:

1. GitHub repo: https://github.com/YueLouis/Web_BDS
2. Settings → Collaborators
3. Add 3 bạn vào repo
4. Họ có thể clone, pull, push code

### Share URL:

Gửi cho team:
```
Production URL: https://your-app.up.railway.app/batdongsan/
GitHub: https://github.com/YueLouis/Web_BDS
```

---

## 📊 PHÂN CÔNG NHÓM (4 người)

### Member 1 (Em - Leader):
- ✅ Setup MySQL Railway
- ✅ Deploy code
- ✅ Invite team
- [ ] Test A01, A02, A03
- [ ] Viết báo cáo A01-A03

### Member 2:
- [ ] Test A04, A05, A06
- [ ] Screenshot vulnerable/secure
- [ ] Viết báo cáo A04-A06

### Member 3:
- [ ] Test A07, A08, A09
- [ ] Screenshot vulnerable/secure
- [ ] Viết báo cáo A07-A09

### Member 4:
- [ ] Test A10
- [ ] Tổng hợp documentation
- [ ] Review toàn bộ báo cáo
- [ ] Viết phần kết luận

---

## 🔧 TROUBLESHOOTING

### Build failed trên Railway:

**Check logs:**
```
Railway dashboard → Service → Logs → Build Logs
```

**Common issues:**
- Java version sai → Check `nixpacks.toml` (phải có JDK 17)
- Maven dependency lỗi → Check `pom.xml`
- Database connection fail → Check ENV variables

**Fix:**
- Thêm/update `nixpacks.toml`:
  ```toml
  [phases.setup]
  nixPkgs = ["jdk17", "maven"]
  ```

### Database connection error:

**Symptoms:**
```
java.sql.SQLException: Access denied for user
```

**Fix:**
1. Verify MYSQL_PUBLIC_URL trong Variables tab
2. Test connection từ local:
   ```bash
   mysql -h shinkansen.proxy.rlwy.net -P 55159 -u root -p railway
   ```
3. Nếu OK local → redeploy Railway service

### App không start:

**Check logs:**
```
[ERROR] Port already in use
```

**Fix:**
- Railway tự động assign PORT
- Code đã handle qua ENV: `${PORT:8080}`
- Restart service: Settings → Restart

### 502 Bad Gateway:

**Cause:**
- App đang start (đợi thêm 1-2 phút)
- App crash → check logs

**Fix:**
1. Check "Logs" tab
2. Nếu thấy lỗi Java → fix code → push lại
3. Railway auto redeploy

---

## ✅ CHECKLIST DEPLOY

- [x] MySQL Railway đã tạo
- [ ] Database đã import (users, listings, customers)
- [ ] Code đã push lên GitHub
- [ ] Railway project đã tạo
- [ ] Deploy from GitHub repo OK
- [ ] ENV variable `MYSQL_PUBLIC_URL` đã set
- [ ] Build thành công
- [ ] Generate domain OK
- [ ] Test endpoints OK
- [ ] Invite team members
- [ ] Share URL với team

---

## 📝 LƯU Ý QUAN TRỌNG

### Railway Free Tier:
- ✅ $5 credit/month
- ✅ ~500 hours runtime
- ⚠️ App sleep sau 30 phút không dùng

### Security:
- ⚠️ **KHÔNG** commit password vào Git
- ✅ Dùng ENV variables
- ✅ Tắt `mode=vulnerable` trên production (hoặc thêm auth)

### Database:
- ✅ Railway MySQL tự động backup
- ✅ Connection pooling enabled
- ⚠️ Cẩn thận với DROP TABLE commands

---

## 🎯 KẾT QUẢ MONG ĐỢI

Sau khi hoàn thành, nhóm có:

- ✅ Public URL: `https://web-bds-production.up.railway.app/batdongsan/`
- ✅ MySQL database trên cloud
- ✅ Auto deploy khi push code
- ✅ 4 người test song song được
- ✅ Logs để debug
- ✅ Monitoring dashboard

---

## 🆘 CẦN TRỢ GIÚP?

### Railway Support:
- Docs: https://docs.railway.app
- Discord: https://discord.gg/railway
- Status: https://status.railway.app

### Project Issues:
- GitHub: https://github.com/YueLouis/Web_BDS/issues

### Team Contact:
- Group chat: Discord/Telegram
- Email: [team emails]

---

**DONE! Giờ em deploy và share với team là xong! 🎉**

Next steps:
1. Import database vào Railway MySQL
2. Deploy code
3. Generate domain
4. Share với team
5. Test 10 OWASP endpoints
6. Viết báo cáo

Good luck! 🚀
