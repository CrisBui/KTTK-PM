# 🚀 RUN GUIDE - Chạy KTTK-PM Frontend

**Các cách chạy Frontend trên khác nhau environments**

---

## 🎯 QUICK CHOICE

**Bán đang dùng cái gì?**

- 🟦 **VS Code** → [VS_CODE_SETUP.md](VS_CODE_SETUP.md)
- 🟦 **IntelliJ IDEA** → [INTELLIJ_SETUP.md](INTELLIJ_SETUP.md)
- 🟩 **PowerShell/Command Line** → [Phần A dưới](#-phần-a-command-line)

---

## 📝 PHẦN A: Command Line

### **PowerShell (Windows)**

```powershell
# Step 1: Navigate to project
cd D:\Ky 2 nam 4\Phân tích thiết kế\KTTK-PM

# Step 2: Compile ✅
.\compile.bat

# Step 3: Run ✅
.\run.bat
```

**✅ LoginFrm window hiện ra!**

---

### **Command Prompt (CMD)**

```bash
cd D:\Ky 2 nam 4\Phân tích thiết kế\KTTK-PM

REM Compile
compile.bat

REM Run
run.bat
```

**✅ Same result!**

---

### **Manual Compile** (No .bat files)

```bash
# If .bat files don't work, use manual Java commands

cd D:\Ky 2 nam 4\Phân tích thiết kế\KTTK-PM\frontend

# Compile
javac -encoding UTF-8 -d build -cp lib/* src/com/kttk/**/*.java

# Run
java -cp build;lib/* com.kttk.App
```

---

## 📝 PHẦN B: VS Code

### **Quickest Way**

```
1. Ctrl + ` (backtick) to open terminal
2. .\compile.bat
3. .\run.bat
4. Done!
```

### **Professional Way**

1. Install **Extension Pack for Java** (Microsoft)
2. Open project folder
3. Create `.vscode/` folder with config files
4. Press **F5** to run

→ See [VS_CODE_SETUP.md](VS_CODE_SETUP.md) for details

---

## 📝 PHẦN C: IntelliJ IDEA

### **Setup Once** (3 mins)

```
1. File → Open → frontend folder
2. File → Project Structure
   - Mark "src" as Sources
   - Add gson-2.10.1.jar to Libraries
3. Build → Build Project
```

### **Run**

```
Shift + F10  →  App launches
```

→ See [INTELLIJ_SETUP.md](INTELLIJ_SETUP.md) for full setup

---

## 🔥 TROUBLESHOOT

### **Error: "compile.bat: The term ... is not recognized"**

**Cause:** PowerShell doesn't load current directory by default

**Solutions:**
```powershell
# Solution 1: Use .\ prefix (WORKS)
.\compile.bat

# Solution 2: Use full path
C:\path\to\compile.bat

# Solution 3: Use cmd.exe instead
cmd /c compile.bat

# Solution 4: Run from cmd.exe not PowerShell
# - Right-click Start
# - Open Windows Terminal
# - Select "Command Prompt" tab
# - Then: compile.bat
```

---

### **Error: "javac is not recognized"**

**Cause:** JDK not in Windows PATH

**Solution:**
```
1. Install JDK 11+ from oracle.com
2. Add to PATH: Control Panel → Advanced System Settings
   - New PATH entry: C:\Program Files\Java\jdk-11\bin
3. Restart terminal
4. Try again
```

**Verify JDK:**
```bash
javac -version
java -version
```

---

### **Error: "Cannot find symbol: com.google.gson"**

**Cause:** Missing gson-2.10.1.jar

**Solution:**
```bash
# Download to frontend/lib/
cd frontend/lib
wget https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar

# Or use PowerShell
Invoke-WebRequest -Uri "https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar" -OutFile "gson-2.10.1.jar"

# Verify file exists
dir gson-2.10.1.jar
```

---

### **App runs but LoginFrm doesn't show**

**Possible causes:**

1. **Backend not running** (OK for now, test UI only)
2. **Console error** - Check terminal output
3. **Graphics issue** - Try: `java -Dsun.java2d.opengl=true ...`

**Debug:**
```bash
# Run with verbose output
java -verbose -cp build;lib/* com.kttk.App

# Or check logs
# Look for [ERROR] or [Exception] in console
```

---

## 📊 COMPARISON TABLE

| Method | Easiest? | Powerful? | Setup Time | Time to Run |
|--------|----------|-----------|-----------|-----------|
| **CMD** | ⭐⭐⭐⭐⭐ | ⭐⭐ | 1 min | 5 sec |
| **PowerShell** | ⭐⭐⭐⭐ | ⭐⭐ | 1 min | 5 sec |
| **PS Scripts** | ⭐⭐⭐⭐⭐ | ⭐⭐⭐ | 2 min | 5 sec |
| **VS Code** | ⭐⭐⭐⭐ | ⭐⭐⭐⭐ | 5 min | 3 sec |
| **IntelliJ** | ⭐⭐⭐⭐ | ⭐⭐⭐⭐⭐ | 10 min | 1 sec |

---

## 🎯 RECOMMENDED

### **For Maximum Simplicity**
```bash
.\compile.bat
.\run.bat
```

### **For Professional Development**
→ Use IntelliJ IDEA or VS Code with proper setup

### **For Quick Testing**
→ PowerShell scripts:
```bash
Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope CurrentUser
.\build.ps1
.\launch.ps1
```

---

## ✅ VERIFICATION STEPS

After running, verify:

```
✅ LoginFrm window appears
✅ Can type in username/password fields
✅ "Đăng nhập" button clickable
✅ "Reset" button clears fields
✅ Terminal shows logs
✅ No red [ERROR] messages
```

If all ✅ → **Frontend is working correctly!**

---

## 🔗 FILE MANIFEST

| File | Purpose | Read Time |
|------|---------|-----------|
| **This file (RUN_GUIDE.md)** | Quick reference | 5 min |
| **VS_CODE_SETUP.md** | Full VS Code guide | 10 min |
| **INTELLIJ_SETUP.md** | Full IntelliJ guide | 10 min |
| compile.bat | Build script (.bat) | - |
| run.bat | Run script (.bat) | - |
| build.ps1 | Build script (.ps1) | - |
| launch.ps1 | Run script (.ps1) | - |

---

## 📲 NEXT STEPS

1. ✅ Run Frontend (this guide)
2. 🧪 Test UI & fingerprint simulation
3. 🚀 Start Nhiệm vụ 1 (Backend) → [NEXT_STEPS.md](NEXT_STEPS.md)
4. 🔗 Integrate Frontend + Backend
5. 🎉 Production deployment

---

## 💡 CHEAT SHEET

```bash
# Fastest way (PowerShell)
cd D:\Ky 2 nam 4\Phân tích thiết kế\KTTK-PM
.\compile.bat && .\run.bat

# Alternative (CMD)
cd D:\Ky 2 nam 4\Phân tích thiết kế\KTTK-PM
compile.bat && run.bat

# Alternative (VS Code)
Ctrl + `     (open terminal)
.\compile.bat
.\run.bat

# Alternative (Manual)
cd frontend
javac -encoding UTF-8 -d build -cp lib/* src/com/kttk/**/*.java
java -cp build;lib/* com.kttk.App
```

---

**Pick one method above and enjoy testing the Frontend!** 🎉

Questions? See [INDEX.md](INDEX.md) for all documentation.
