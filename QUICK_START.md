# 🚀 QUICK START - Frontend Java Swing

## Yêu cầu
- **JDK 11+** cài đặt sẵn và thêm vào PATH
- **VS Code** với Extension: Extension Pack for Java

---

## Bước 1: Tải Gson (1 lần duy nhất)

**Windows PowerShell:**
```powershell
cd frontend/lib
Invoke-WebRequest -Uri "https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar" -OutFile "gson-2.10.1.jar"
```

**hoặc curl:**
```bash
curl -o gson-2.10.1.jar https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar
```

---

## Bước 2: Biên dịch

**Option A: Dùng Script (Windows)**
```bash
.\compile.bat
```

**Option B: Manual**
```bash
javac -encoding UTF-8 -d frontend/build -cp frontend/lib/* frontend/src/com/kttk/**/*.java
```

---

## Bước 3: Chạy

**Option A: Dùng Script**
```bash
.\run.bat
```

**Option B: Manual**
```bash
java -cp frontend/build;frontend/lib/* com.kttk.App
```

---

## 🧪 Test LoginFrm

**Default Test Credentials (Backend phải có):**
- Username: `admin`
- Password: `password123`

**Note:** Backend phải chạy tại `http://localhost:8080` trước khi test login.

---

## 📁 File Structure Quick Reference

```
frontend/
├── src/com/kttk/           ← Toàn bộ source code Java
├── lib/                    ← External JARs (Gson, etc)
├── build/                  ← Compiled .class files (auto-generated)
```

---

## ⚙️ Config

**Thay đổi Backend URL:** File `frontend/src/com/kttk/dao/EmployeeDAO.java`
```java
private static final String API_BASE_URL = "http://localhost:YOUR_PORT/api";
```

---

## 🐛 Troubleshoot

| Problem | Solution |
|---------|----------|
| `'javac' is not recognized` | Thêm JDK vào PATH: `C:\Program Files\Java\jdk-XX\bin` |
| `class not found: com.google.gson` | Kiểm tra `gson-2.10.1.jar` có trong `frontend/lib/` |
| `Connection refused` | Backend chưa chạy. Start Spring Boot Server trước |
| `401 Unauthorized` | JWT Token hết hạn hoặc sai credentials |

---

**Xong! App sẽ mở LoginFrm 🎉**
