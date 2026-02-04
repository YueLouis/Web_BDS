# ✅ CHECKLIST DEPLOY RAILWAY

## Trước khi deploy

- [ ] Code đã test local OK
- [ ] Database schema đã test
- [ ] Tất cả dependencies trong pom.xml
- [ ] ConfigUtil đọc được ENV variables
- [ ] .gitignore đã có target/, .idea/

## Setup GitHub

- [ ] Tạo repo mới trên GitHub: `demo-batdongsan-owasp`
- [ ] Repo đặt Public (để team access)
- [ ] Add team members làm collaborators

```bash
cd "D:\Học kì 6 2025-2026\An toàn Web WASE\demobatdongsan\demobatdongsan"
git init
git add .
git commit -m "Initial commit - OWASP Top 10 Demo"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/demo-batdongsan-owasp.git
git push -u origin main
```

## Setup Railway

- [ ] Đăng ký Railway: https://railway.app
- [ ] Login bằng GitHub
- [ ] Click "New Project"
- [ ] Chọn "Deploy from GitHub repo"
- [ ] Chọn repo `demo-batdongsan-owasp`
- [ ] Đợi Railway detect Maven

## Add MySQL Database

- [ ] Click "New" → "Database" → "Add MySQL"
- [ ] Đợi MySQL khởi động
- [ ] Copy connection string

## Configure ENV Variables

Trong service web, tab "Variables", thêm:

```
DATABASE_URL=mysql://<MYSQLHOST>:<MYSQLPORT>/<MYSQL_DATABASE>
DATABASE_USERNAME=root (hoặc từ MySQL service)
DATABASE_PASSWORD=<từ MySQL service>
PORT=8080
```

Railway tự động fill từ MySQL service.

## Import Database Schema

```bash
# Lấy connection string từ Railway MySQL
# Dùng MySQL Workbench hoặc CLI:
mysql -h <host> -P <port> -u <user> -p<password> <database> < src/main/resources/database.sql
```

## Deploy & Test

- [ ] Railway auto deploy sau khi push code
- [ ] Check logs: Railway dashboard → service → "Logs"
- [ ] Nếu lỗi: đọc log → fix → push lại
- [ ] Generate domain: Settings → "Generate Domain"
- [ ] Test URL: `https://your-app.up.railway.app/batdongsan/`

## Test Endpoints

- [ ] Home page loads: `/batdongsan/`
- [ ] Login API: `/batdongsan/api/login`
- [ ] Search API: `/batdongsan/api/listings/search`
- [ ] Upload API: `/batdongsan/api/upload`
- [ ] SSRF API: `/batdongsan/admin/fetch-image`

```bash
# Test login
curl -X POST https://your-app.up.railway.app/batdongsan/api/login \
  -d "username=admin&password=password123&mode=secure"
```

## Invite Team

- [ ] Railway dashboard → Project Settings → "Members"
- [ ] Invite 3 bạn bằng email/GitHub
- [ ] Hoặc share GitHub repo và họ tự deploy

## Share với Team

- [ ] Gửi URL public: `https://your-app.up.railway.app/batdongsan/`
- [ ] Gửi GitHub repo: `https://github.com/YOUR_USERNAME/demo-batdongsan-owasp`
- [ ] Share file `TEAM_SETUP.md`
- [ ] Share file `README_OWASP.md`

## Phân công test OWASP

- [ ] Member 1: A01, A02, A03
- [ ] Member 2: A04, A05, A06
- [ ] Member 3: A07, A08, A09
- [ ] Member 4: A10 + tổng hợp báo cáo

## Document cho báo cáo

- [ ] Screenshot vulnerable mode
- [ ] Screenshot secure mode
- [ ] Logs/evidence
- [ ] Network traces (Burp/Postman)
- [ ] Code snippets
- [ ] URL deploy

---

## Troubleshooting

### Build failed
- Check Java version: nixpacks.toml → `jdk17`
- Check Maven command: railway.json → buildCommand
- Read logs: Railway dashboard

### Database connection failed
- Check ENV variables
- Test connection local first
- Verify MySQL service running

### Port binding error
- Railway auto-assigns PORT
- Code phải đọc từ ENV: `${PORT:8080}`

### 502 Bad Gateway
- App chưa start xong (đợi thêm)
- Check logs xem lỗi gì
- Có thể cần restart service

---

## Cost Estimate (Railway Free Tier)

- ✅ $5 credit/month
- ✅ ~500 hours runtime
- ✅ 1GB RAM
- ✅ 1GB storage

**Dự tính:** Đủ cho 4 người test + demo trong 1 tháng.

---

## Alternative Platforms (nếu Railway không được)

1. **Render.com** - Free, auto-sleep
2. **Fly.io** - Free 3 VMs
3. **Heroku** - Cần credit card
4. **DigitalOcean App Platform** - $5/month

---

## DONE! 🎉

Khi xong checklist này, nhóm có:
- ✅ Public URL để demo
- ✅ Shared database
- ✅ Auto deploy từ GitHub
- ✅ 4 người làm song song

**Next:** Mỗi người test lỗ hổng được assign → Screenshot → Viết báo cáo → Submit!
