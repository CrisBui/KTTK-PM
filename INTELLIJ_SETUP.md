# 🔧 INTELLIJ IDEA SETUP GUIDE

**Run KTTK-PM Frontend on IntelliJ IDEA**

---

## ⚡ Quick Setup (5 steps)

### **Step 1: Open Project**

```
File → Open
→ D:\Ky 2 nam 4\Phân tích thiết kế\KTTK-PM\frontend
→ OK
```

### **Step 2: Configure Project Structure**

**Mark source folder:**
```
File → Project Structure (Ctrl + Alt + Shift + S)
→ Modules tab
→ Sources section
→ Right-click "src" folder → "Sources" (mark as source)
→ Right-click "build" folder → "Excluded" (mark as excluded)
→ OK
```

### **Step 3: Add Libraries**

```
File → Project Structure (Ctrl + Alt + Shift + S)
→ Libraries tab (left sidebar)
→ Click + (add library)
→ Java
→ Browse to: frontend/lib/gson-2.10.1.jar
→ Select module: "frontend"
→ OK
```

### **Step 4: Mark Root as Project**

```
Right-click "src" folder in Project tree
→ Mark Directory as → Sources Root
```

### **Step 5: Build & Run**

```
Build → Build Project (Ctrl + F9)
→ Output: Build complete ✓

Run → Run 'App' (Shift + F10)
→ Select: App (main class)
→ LoginFrm window appears ✓
```

---

## 🎯 **Detailed Setup**

### **Project Structure**

IntelliJ should recognize:
```
KTTK-PM/frontend/
├── src/                    ← Mark as "Sources"
│   └── com/kttk/
├── lib/                    ← Contains gson-2.10.1.jar
└── build/                  ← Will be auto-generated
```

### **Configure JDK**

```
File → Project Structure
→ Project section (left)
→ Set "Project SDK" to JDK 11+ (or higher)
→ If no JDK listed: Click "Add SDK" → path to JDK
→ OK
```

### **Add Gson to Classpath**

```
File → Project Structure
→ Libraries (left)
→ + button → Java
→ Select: frontend/lib/gson-2.10.1.jar
→ Apply to module: "kttk-pm" or "frontend"
→ OK
```

---

## 🚀 **Run Configurations**

### **Automatic (No config needed)**

```
Right-click App.java
→ Run 'App.main()'
```

### **Or Create Run Configuration**

```
Run → Edit Configurations
→ + Add Configuration
→ Select "Application"

Settings:
- Name: "KTTK-PM App"
- Main class: com.kttk.App
- Module: frontend
- JRE: JDK 11+ (default)
- Working directory: $ProjectFileDir$
- Include libraries: Yes

→ OK
→ Run → Run 'KTTK-PM App' (Shift + F10)
```

---

## 🛠️ **Build Options**

### **Option 1: IntelliJ Compiler** (Easiest)
```
Build → Build Project (Ctrl + F9)
Build → Rebuild Project (Ctrl + Shift + F9)
```

### **Option 2: Maven** (if configured)
```
View → Tool Windows → Maven
→ Right-click project
→ Build
```

### **Option 3: Gradle** (if configured)
```
View → Tool Windows → Gradle
→ Double-click: build
```

### **Option 4: Manual Compile**
```
Terminal (Alt + F12)
cd frontend
javac -encoding UTF-8 -d build -cp lib/* src/com/kttk/**/*.java
java -cp build;lib/* com.kttk.App
```

---

## 🐛 **Debugging**

### **Set Breakpoint**
```
Click left of line number
→ Red dot appears
```

### **Debug App**
```
Right-click App.java
→ Debug 'App.main()'

Or: Shift + F9
```

### **Debug Controls**
```
F8 - Step over
F7 - Step into
Shift + F8 - Step out
F9 - Resume execution
```

### **Debug Views**
```
View → Tool Windows
→ Debugger
→ Variables tab (inspect local variables)
→ Watches tab (custom expressions)
→ Console tab (debug output)
```

---

## 📦 **Project Structure View**

IntelliJ should show:

```
frontend (root)
├── src
│   └── com/kttk
│       ├── ui
│       │   ├── LoginFrm.java
│       │   └── EmployeeManagementFrm.java
│       ├── service
│       │   └── SessionManager.java
│       ├── device
│       │   ├── DeviceHelper.java
│       │   └── FingerprintListener.java
│       ├── dao
│       │   └── EmployeeDAO.java
│       ├── model
│       │   ├── LoginRequest.java
│       │   ├── LoginResponse.java
│       │   ├── NhanVien.java
│       │   └── MauVanTay.java
│       └── App.java
├── lib
│   └── gson-2.10.1.jar
└── build (generated)
    └── com/kttk/.../*.class
```

---

## ⚡ **Useful Keyboard Shortcuts**

| Shortcut | Action |
|----------|--------|
| Ctrl + F9 | Build project |
| Shift + F10 | Run |
| Shift + F9 | Debug |
| Alt + F12 | Terminal |
| Ctrl + Alt + Shift + S | Project Structure |
| F12 | Go to definition |
| Ctrl + B | Find usages |
| Ctrl + Space | Code completion |
| Ctrl + / | Comment/Uncomment |
| Alt + Insert | Generate code (getters, setters) |

---

## 🔍 **Code Analysis**

### **IntelliJ Features**

```
Analyze → Run Inspection by Name
→ Find code issues
→ Quick fixes

View → Show Error Description (Alt + Enter)
→ See and fix errors

Analyze → Code Cleanup
→ Format & optimize code
```

---

## 📊 **Testing**

To test individual classes:

```
Right-click file → Run
→ Runs main() method if present

Or create Unit Tests:
Right-click package → New → Java Class
→ Write test methods
→ Run as JUnit test
```

---

## ✅ **Checklist**

- [ ] JDK 11+ configured in Project Structure
- [ ] "src" folder marked as Sources
- [ ] "build" folder marked as Excluded
- [ ] gson-2.10.1.jar added to Libraries
- [ ] App.java recognized (no red errors)
- [ ] Build successful (Build → Build Project)
- [ ] Can run App (Run 'App.main()')
- [ ] LoginFrm appears on screen

---

## 🎯 **Fastest Workflow**

```
1. Open: frontend/ folder
2. Configure: JDK + src + lib
3. Build: Ctrl + F9
4. Run: Shift + F10
5. Done! ✓
```

---

## 📞 **Troubleshoot**

| Issue | Solution |
|-------|----------|
| "Cannot resolve symbol 'com'" | Mark "src" as Sources Root |
| "Cannot find Gson" | Add gson JAR to Libraries in Project Structure |
| "No JDK selected" | Configure JDK in File → Project Structure |
| Red errors but should compile | Invalidate cache: File → Invalidate Caches |
| Build fails | Check console for errors, rebuild: Ctrl + Shift + F9 |

---

## 🎓 **IntelliJ Professional Tips**

### **Quick Actions** (Alt + Enter)
```
- Extract variable
- Extract method
- Convert to lambda
- Create test
```

### **Refactoring** (Ctrl + Alt + Shift + T)
```
- Rename
- Extract method
- Inline
- Safe delete
```

### **Code Generation** (Alt + Insert)
```
- Generate getters/setters
- Generate constructor
- Generate toString()
- Generate equals/hashCode
```

---

**Happy Coding in IntelliJ IDEA!** 🎉
