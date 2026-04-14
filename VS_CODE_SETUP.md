# 🔧 VS CODE SETUP GUIDE

**Run KTTK-PM Frontend on VS Code**

---

## ⚡ Quick Setup (3 steps)

### **Step 1: Install Extensions** (5 min)

```
Ctrl + Shift + X  → Extensions
Search: "Extension Pack for Java"
Click Install (Microsoft official)
```

**Installs:**
- Language Support for Java
- Debugger for Java
- Test Runner for Java
- Maven for Java
- Project Manager for Java
- Visual Studio IntelliCode

### **Step 2: Open Folder**

```
File → Open Folder
→ D:\Ky 2 nam 4\Phân tích thiết kế\KTTK-PM
→ OK
```

### **Step 3: Open Terminal & Compile**

```
Ctrl + ` (backtick)
→ Terminal opens (PowerShell)

.\compile.bat
→ [OK] Compilation successful!

.\run.bat
→ LoginFrm window appears ✓
```

---

## 🎨 **Better Way: Configure VS Code**

### **Create .vscode/settings.json**

Create file: `.vscode/settings.json` in project root

```json
{
    "java.project.sourcePaths": ["frontend/src"],
    "java.project.outputPath": "frontend/build",
    "java.project.referencedLibraries": ["frontend/lib/**/*.jar"],
    "java.configuration.updateBuildConfiguration": "automatic",
    "java.home": "C:\\Program Files\\Java\\jdk-11",
    "[java]": {
        "editor.defaultFormatter": "redhat.java",
        "editor.formatOnSave": true
    }
}
```

### **Create .vscode/launch.json**

Create file: `.vscode/launch.json` in project root

```json
{
    "version": "0.2.0",
    "configurations": [
        {
            "type": "java",
            "name": "Launch App",
            "request": "launch",
            "mainClass": "com.kttk.App",
            "projectName": "kttk-pm",
            "preLaunchTask": "build",
            "console": "integratedTerminal"
        }
    ]
}
```

### **Create .vscode/tasks.json**

Create file: `.vscode/tasks.json` in project root

```json
{
    "version": "2.0.0",
    "tasks": [
        {
            "label": "build",
            "type": "shell",
            "command": ".\\compile.bat",
            "group": {
                "kind": "build",
                "isDefault": true
            },
            "problemMatcher": []
        },
        {
            "label": "run",
            "type": "shell",
            "command": ".\\run.bat",
            "dependsOn": ["build"],
            "group": {
                "kind": "test",
                "isDefault": true
            }
        }
    ]
}
```

---

## 🚀 **Now Run with VS Code Built-in**

### **Option 1: Click Run Button**
```
Open App.java
→ Look for "Run" button above class
→ Click "Run" or "Run and Debug"
```

### **Option 2: Use Command Palette**
```
Ctrl + Shift + P
→ Type "Run Task"
→ Select "run"
→ App launches
```

### **Option 3: Use F5 (Debug)**
```
F5  →  Launches with debugger attached
       Can set breakpoints, inspect variables, etc.
```

### **Option 4: Terminal (Always works)**
```
Ctrl + `
.\compile.bat
.\run.bat
```

---

## 🐛 **Debugging in VS Code**

### **Set Breakpoint**
```
Click on line number in editor
→ Red dot appears
```

### **Run Debugger**
```
F5  →  Execution pauses at breakpoint
Hover over variables to inspect
Step over (F10), Step in (F11), Continue (F5)
```

### **Debug Console**
```
Ctrl + Shift + Y
→ View debug output
→ Evaluate expressions
```

---

## 📊 **VS Code Recommended Extensions**

| Extension | Purpose |
|-----------|---------|
| Extension Pack for Java | Official Java support |
| Debugger for Java | Debug mode |
| Code Runner | Quick exec any code |
| Java Test Runner | Unit testing |
| Gradle for Java | Build tool (optional) |

---

## 💡 **Pro Tips**

### **Keyboard Shortcuts**
```
Ctrl + B          - Toggle sidebar
Ctrl + Shift + E  - Explorer view
Ctrl + Shift + D  - Debug view
Ctrl + Shift + X  - Extensions
Ctrl + `          - Terminal
F1                - Command Palette
```

### **IntelliSense**
```
Ctrl + Space   - Show suggestions
Ctrl + Shift + Space  - Show parameters
F12  - Go to definition
Shift + F12  - Find all references
```

### **Formatting**
```
Alt + Shift + F  - Format document
Ctrl + K, Ctrl + F  - Format selection
```

---

## ✅ **Checklist**

- [ ] JDK 11+ installed
- [ ] Java Extension Pack installed
- [ ] Gson library downloaded (`frontend/lib/gson-2.10.1.jar`)
- [ ] Workspace opened
- [ ] `.vscode/` files created
- [ ] Can compile with `.\compile.bat`
- [ ] App runs successfully
- [ ] LoginFrm appears on screen

---

## 🎯 **Fastest Workflow**

```bash
# Terminal (Ctrl + `)
.\compile.bat
.\run.bat

# Result: LoginFrm window ✓
```

**That's it!** 🚀

---

## 📞 **Troubleshoot**

| Issue | Solution |
|-------|----------|
| Java not found | Add JDK to PATH or `java.home` in settings.json |
| Gson not found | Check `frontend/lib/gson-2.10.1.jar` exists |
| Cannot find symbol | Run `Ctrl + Shift + B` to force rebuild |
| Extension not working | Reload VS Code: `Ctrl + R` |

---

**Happy Coding in VS Code!** 💻
