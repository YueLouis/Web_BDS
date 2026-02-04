# ✅ HƯỚNG DẪN CHẠY ĐÚNG VÀO RAILWAY MySQL

## ❌ VẤN ĐỀ CŨ

File `setup_database.sql` tạo database MỚI tên `batdongsan_db`:
```sql
CREATE DATABASE IF NOT EXISTS batdongsan_db  ← SAI
USE batdongsan_db
```

→ Không dùng database `railway` có sẵn trên Railway!

---

## ✅ GIẢI PHÁP MỚI

Mình đã tạo file mới: **`railway_database.sql`**

File này:
- ✅ Dùng database `railway` có sẵn
- ✅ KHÔNG tạo database mới
- ✅ Chỉ tạo tables + insert data

---

## 🚀 CÁCH CHẠY ĐÚNG (2 PHÚT)

### Bước 1: Mở MySQL Workbench

Click vào connection: **"Railway - Web BDS"**

### Bước 2: Chạy script MỚI

1. File → **Open SQL Script**
2. Chọn file: **`railway_database.sql`** (FILE MỚI!)
   ```
   D:\Học kì 6 2025-2026\An toàn Web WASE\demobatdongsan\demobatdongsan\railway_database.sql
   ```
3. Click **Execute** (⚡)
4. Xem kết quả output:
   ```
   USERS TABLE:
   id | username | role  | locked
   ---+----------+-------+-------
   1  | admin    | ADMIN | 0
   2  | user1    | USER  | 0
   3  | user2    | USER  | 0

   LISTINGS TABLE:
   id | title                    | location          | owner_id
   ---+--------------------------+-------------------+---------
   1  | Căn hộ Quận 1 cao cấp   | Quận 1, TP.HCM   | 2
   ...

   SUMMARY:
   total_users: 3
   total_listings: 4
   total_customers: 3
   ```

### Bước 3: Verify trong Schemas panel

Trong MySQL Workbench, bên trái:
```
railway/
├── Tables/
│   ├── customers ✅
│   ├── listings ✅
│   └── users ✅
```

**✅ Thấy 3 tables → XONG!**

---

## 🔧 NẾU VẪN SAI DATABASE

### Check database hiện tại:

```sql
SELECT DATABASE();
```

Phải trả về: `railway`

### Nếu sai, chuyển về railway:

```sql
USE railway;
```

Rồi chạy lại script!

### Lỗi Safe Mode (Error 1175):

**Lỗi:**
```
Error Code: 1175. You are using safe update mode...
```

**Đã FIX trong script!** File `railway_database.sql` đã có:
```sql
SET SQL_SAFE_UPDATES = 0;  -- Tắt safe mode tạm
-- ... xóa data ...
SET SQL_SAFE_UPDATES = 1;  -- Bật lại
```

**Hoặc tắt manual:**

1. MySQL Workbench → Edit → Preferences
2. SQL Editor → Scroll xuống
3. **Bỏ tick:** "Safe Updates (rejects UPDATEs and DELETEs with no restrictions)"
4. Click OK
5. Query → Reconnect to Server
6. Chạy lại script

---

## 💡 SO SÁNH 2 FILE

| File | Tạo DB mới? | Dùng cho |
|------|-------------|----------|
| `setup_database.sql` | ✅ Có | Local MySQL |
| `railway_database.sql` | ❌ Không | Railway MySQL |

**→ Dùng `railway_database.sql` cho Railway!**

---

## 📸 KẾT QUẢ ĐÚNG

Sau khi chạy xong, em phải thấy:

### Trong Object Browser (bên trái):
```
railway
└── Tables
    ├── customers (3 rows)
    ├── listings (4 rows)
    └── users (3 rows)
```

### Query result:
```sql
SELECT * FROM railway.users;
-- Phải có 3 users: admin, user1, user2
```

**✅ Nếu thấy như này → Database Railway đã OK!**

---

## ⚡ QUICK FIX

Nếu em vừa chạy nhầm và tạo `batdongsan_db`:

```sql
-- Xóa database nhầm (nếu có)
DROP DATABASE IF EXISTS batdongsan_db;

-- Chuyển về railway
USE railway;

-- Chạy lại railway_database.sql
```

---

## 🎯 CHECKLIST

- [ ] Mở MySQL Workbench
- [ ] Click connection "Railway - Web BDS"
- [ ] File → Open SQL Script → Chọn **`railway_database.sql`**
- [ ] Execute
- [ ] Verify: `SELECT DATABASE();` → railway ✅
- [ ] Verify: `SHOW TABLES;` → users, listings, customers ✅
- [ ] Verify: `SELECT COUNT(*) FROM users;` → 3 ✅

---

## ✅ XONG RỒI THÌ SAO?

Sau khi Railway MySQL có data:

1. **Deploy code lên Railway** (5 phút)
2. **Test app trên Railway** (2 phút)
3. **Share với team** (1 phút)

→ Đọc file: `DEPLOY_RAILWAY_FINAL.md`

---

**Giờ em chạy lại file `railway_database.sql` nhé!** 🚀
