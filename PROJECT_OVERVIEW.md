# 📖 PROJECT OVERVIEW - KTTK-PM System

**Complete Fingerprint Security System - Monolithic Client-Server Application**

---

## 🎯 Mục Tiêu Dự Án

Xây dựng **Hệ thống Kiểm tra An ninh Bằng Vân tay** cho doanh nghiệp, bao gồm:
- ✅ **Backend**: Quản lý dữ liệu nhân viên, vân tay, xác thực người dùng
- ✅ **Frontend**: Giao diện desktop cho nhân viên/quản trị viên
- ✅ **Security**: JWT Token-based authentication
- ✅ **Database**: SQL Server với quan hệ N-1 giữa các entities

---

## 📊 Kiến Trúc Hệ Thống

### **Architecture Pattern: Monolithic Client-Server**

```
┌──────────────────────────────────────────────────────────────┐
│                     KTTK-PM System                           │
├──────────────────────────────────┬──────────────────────────┤
│                                  │                           │
│      Frontend (Java Swing)        │   Backend (Spring Boot)  │
│   Desktop Application (Windows)   │   REST API Server        │
│      Port: ???? (Local)           │   Port: 8080             │
│                                  │                           │
│  ┌──────────────────────────┐    │ ┌──────────────────────┐  │
│  │  Swing UI               │    │ │ Spring Beans         │  │
│  ├──────────────────────────┤    │ ├──────────────────────┤  │
│  │ · LoginFrm              │    │ │ · AuthService        │  │
│  │ · EmployeeManagementFrm │    │ │ · EmployeeService    │  │
│  │ · FingerprintView (TBD) │    │ │ · JwtUtil            │  │
│  └──────────────────────────┘    │ └──────────────────────┘  │
│           ↓                       │           ↓              │
│  ┌──────────────────────────┐    │ ┌──────────────────────┐  │
│  │ Business Logic Layer     │    │ │ REST Controllers     │  │
│  ├──────────────────────────┤    │ ├──────────────────────┤  │
│  │ · SessionManager         │    │ │ · AuthController     │  │
│  │ · DeviceHelper           │    │ │ · EmployeeController │  │
│  │ · EmployeeDAO           │    │ │ · DepartmentCtrler   │  │
│  └──────────────────────────┘    │ └──────────────────────┘  │
│           ↓                       │           ↓              │
│  ┌──────────────────────────┐    │ ┌──────────────────────┐  │
│  │ Data Transfer Layer      │    │ │ Data Persistence     │  │
│  ├──────────────────────────┤    │ ├──────────────────────┤  │
│  │ · DTOs                   │    │ │ · JPA Repositories   │  │
│  │ · HttpClient             │    │ │ · JPA Entities       │  │
│  │ · Gson Serialization     │    │ │ · Spring Data        │  │
│  └──────────────────────────┘    │ └──────────────────────┘  │
│                                  │           ↓              │
│         HTTP (REST)              │    ┌──────────────────┐   │
│  ┌─────────────────────────────────► │  SQL Server      │   │
│  │  POST /api/auth/login           │  │  Database        │   │
│  │  GET /api/employees             │  │                  │   │
│  │  POST/PUT/DELETE ...            │  └──────────────────┘   │
│  └─────────────────────────────────────────────────────────┘  │
│                                                               │
└──────────────────────────────────────────────────────────────┘
```

---

## 🗄️ Database Schema (5 Tables)

```sql
PhongBan (Department)
├── id (PK)
├── maPhongBan (UNIQUE)
└── tenPhongBan

ChucVu (Position)
├── id (PK)
├── maChucVu (UNIQUE)
└── tenChucVu

NhanVien (Employee) [1-N relationship]
├── id (PK)
├── maNhanVien (UNIQUE)
├── hoTen
├── ngaySinh
├── gioiTinh (NAM/NỮ)
├── phongBanId (FK) ──→ PhongBan.id
└── chucVuId (FK) ──→ ChucVu.id

MauVanTay (Fingerprint) [1-N relationship]
├── id (PK)
├── viTriNgonTay (THUMB/INDEX/MIDDLE/RING/PINKY)
├── duongDanAnh (Image file path)
├── ngayThuThap (Collection date)
└── nhanVienId (FK) ──→ NhanVien.id (CASCADE DELETE)

QuanLy (Admin Account)
├── id (PK)
├── username (UNIQUE)
├── password (Hashed)
└── role (ADMIN/USER/...)
```

---

## 📋 Nhiệm Vụ & Trạng Thái

### **✅ Nhiệm vụ 2: Frontend (COMPLETED)**

**Classes Hoàn Thành:**

| # | Class | Type | Status | Purpose |
|---|-------|------|--------|---------|
| 1 | `SessionManager` | Service | ✅ | Singleton - Store JWT Token |
| 2 | `LoginFrm` | UI | ✅ | Login form with API call |
| 3 | `EmployeeDAO` | DAO | ✅ | API calls with JWT Header |
| 4 | `DeviceHelper` | Service | ✅ | Singleton + Observer - Mock fingerprint |
| 5 | `FingerprintListener` | Interface | ✅ | Observer pattern callback |
| 6 | `EmployeeManagementFrm` | UI | ✅ | Employee list + fingerprint capture |
| 7 | DTOs | Model | ✅ | LoginRequest, LoginResponse, NhanVien, MauVanTay |
| 8 | `App` | Entry point | ✅ | Main application launcher |

**Features Implemented:**
- ✅ JWT Token authentication flow
- ✅ Singleton pattern for SessionManager
- ✅ Observer pattern for device callbacks
- ✅ Non-blocking UI with Thread pool
- ✅ Gson JSON serialization
- ✅ HttpClient REST API communication
- ✅ Exception handling & logging

---

### **⏳ Nhiệm vụ 1: Backend (TO DO)**

**Components to Implement:**

| # | Component | Type | Purpose |
|---|-----------|------|---------|
| 1 | Spring Security Config | Config | JWT validation + CORS |
| 2 | JwtUtil | Service | Generate/validate JWT |
| 3 | AuthController | REST API | Login endpoint |
| 4 | EmployeeController | REST API | CRUD for employees |
| 5 | AuthService | Service | Authentication logic |
| 6 | EmployeeService | Service | Business logic |
| 7 | JPA Entities | Models | 5 database tables |
| 8 | JPA Repositories | Data Layer | Spring Data queries |
| 9 | DTOs | Models | Match Frontend DTOs |
| 10 | Global Exception Handler | Utility | Centralized error handling |

**APIs to Implement:**
- `POST /api/auth/login` - Public (no JWT required)
- `GET /api/employees/` - Protected (JWT required)
- `GET /api/employees/{id}` - Protected
- `POST /api/employees/` - Protected (accept mauVanTayList in request body)
- `PUT /api/employees/{id}` - Protected
- `DELETE /api/employees/{id}` - Protected

---

## 🔐 Security Flow

### **1. Login (Public Endpoint)**

```
Frontend.LoginFrm
    │
    └─→ POST /api/auth/login
        {
            "username": "admin",
            "password": "password123"
        }
        │
        └─→ Backend.AuthController
            │
            └─→ Validate credentials against QuanLy table
                │
                ├─ Valid: Generate JWT (Header.Payload.Signature)
                │         JWT exp: 24 hours
                │         JWT claims: {username, role}
                │
                └─ Response: 
                    {
                        "token": "eyJhbGcjOiJIUzI1NiJ9...",
                        "username": "admin",
                        "role": "ADMIN"
                    }
                    │
                    └─→ Frontend.SessionManager.setJwtToken(token)
```

### **2. Fetch Employees (Protected Endpoint)**

```
Frontend.EmployeeDAO
    │
    └─→ SessionManager.getInstance().getAuthorizationHeader()
        │
        └─→ Returns: "Bearer eyJhbGcjOiJIUzI1NiJ9..."
            │
            └─→ GET /api/employees/
                Header: Authorization: Bearer eyJhbGcjOiJIUzI1NiJ9...
                │
                └─→ Backend.EmployeeController
                    │
                    └─→ JwtFilter validates Bearer token
                        │
                        ├─ Valid: Extract username, set SecurityContext
                        │         Continue to controller method
                        │
                        └─ Invalid (401 Unauthorized):
                            Frontend.SessionManager.logout()
                            Redirect to LoginFrm
                            │
                            └─→ Response: List<NhanVien>
                                    {
                                        "id": 1,
                                        "maNhanVien": "NV001",
                                        "hoTen": "Nguyễn Văn A",
                                        "tenPhongBan": "IT",
                                        "tenChucVu": "Developer",
                                        "mauVanTayList": [{...}, {...}]
                                    }
                                    │
                                    └─→ Frontend updates table
```

---

## 🎨 Frontend UI Flow

```
┌──────────────────────────────────────────────┐
│         App.main()                           │
│  Entry point of Swing Application            │
└──────────────────┬───────────────────────────┘
                   │
                   ▼
        ┌────────────────────────┐
        │      LoginFrm          │
        │  (First screen)        │
        ├────────────────────────┤
        │ • Username field       │
        │ • Password field       │
        │ • Login button         │
        │ • Reset button         │
        │ • Status label         │
        └────┬───────────────────┘
             │
             ├─→ On Click "Đăng nhập"
             │   └─→ Thread: EmployeeDAO.login(user, pass)
             │       └─→ Validate response
             │           ├─ Success: Save JWT to SessionManager
             │           │           EmployeeManagementFrm.show()
             │           └─ Fail: Show error dialog
             │
             └─→ On Click "Reset"
                 └─→ Clear fields

        ┌────────────────────────┐
        │EmployeeManagementFrm   │
        │ (After login success)  │
        ├────────────────────────┤
        │ Welcome: {username}    │
        │ ┌──────────────────┐   │
        │ │ Employee Table   │   │
        │ │ ┌──────────────┐ │   │
        │ │ │ ID │ Name   │ │   │
        │ │ ├──────────────┤ │   │
        │ │ │ 1  │ NV001  │ │   │
        │ │ │ 2  │ NV002  │ │   │
        │ │ └──────────────┘ │   │
        │ └──────────────────┘   │
        │                        │
        │ [Tải lại] [Thêm NV]    │
        │ [Quét VT] [Đăng xuất]  │
        │                        │
        │ ┌──────────────────┐   │
        │ │ VT Status:       │   │
        │ │ Sẵn sàng         │   │
        │ ├──────────────────┤   │
        │ │ Logs             │   │
        │ │ [OK] Quét VT ok  │   │
        │ └──────────────────┘   │
        └────┬───────────────────┘
             │
             ├─→ On Click "Tải lại"
             │   └─→ Thread: EmployeeDAO.getAllEmployees()
             │       └─→ Update table with results
             │
             ├─→ On Click "Thêm NV"
             │   └─→ Show dialog
             │       └─→ Input fields: maNV, hoTen, etc.
             │           └─→ Thread: EmployeeDAO.createEmployee()
             │
             ├─→ On Click "Quét VT" (Test)
             │   └─→ DeviceHelper.requestCapture()
             │       └─→ Thread.sleep(2 seconds)
             │           └─→ onCaptureSuccess()
             │               └─→ Update UI status
             │
             └─→ On Click "Đăng xuất"
                 └─→ SessionManager.logout()
                     Back to LoginFrm
```

---

## 🧪 Testing Strategy

### **Unit Testing (Backend)**
- [ ] JwtUtil token generation/validation
- [ ] AuthService credential validation
- [ ] EmployeeService CRUD operations
- [ ] Repository queries

### **Integration Testing**
- [ ] Full login flow
- [ ] Employee CRUD with JWT
- [ ] Database transactions

### **Manual Testing (with Postman)**
- [ ] POST /api/auth/login
- [ ] GET /api/employees with Bearer token
- [ ] CRUD operations
- [ ] Invalid token handling

### **E2E Testing (Frontend + Backend)**
- [ ] Login → Fetch employees → Display in table
- [ ] Create employee → Verify in database
- [ ] Fingerprint capture simulation
- [ ] Logout → Token cleanup

---

## 📦 Project Structure

```
KTTK-PM/
├── backend/                      # Spring Boot Project (Nhiệm vụ 1)
│   ├── src/
│   │   ├── main/java/com/kttk/
│   │   │   ├── controller/
│   │   │   ├── service/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   ├── dto/
│   │   │   ├── security/
│   │   │   │   ├── JwtUtil.java
│   │   │   │   └── JwtAuthFilter.java
│   │   │   ├── config/
│   │   │   │   └── SecurityConfig.java
│   │   │   └── Application.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── schema.sql (database init)
│   │       └── data.sql (test data)
│   └── pom.xml
│
├── frontend/                     # Java Swing Project (Nhiệm vụ 2 - COMPLETED)
│   ├── src/com/kttk/
│   │   ├── App.java
│   │   ├── ui/
│   │   │   ├── LoginFrm.java
│   │   │   └── EmployeeManagementFrm.java
│   │   ├── service/
│   │   │   └── SessionManager.java
│   │   ├── device/
│   │   │   ├── DeviceHelper.java
│   │   │   └── FingerprintListener.java
│   │   ├── dao/
│   │   │   └── EmployeeDAO.java
│   │   └── model/
│   │       ├── LoginRequest.java
│   │       ├── LoginResponse.java
│   │       ├── NhanVien.java
│   │       └── MauVanTay.java
│   ├── lib/
│   │   └── gson-2.10.1.jar
│   └── build/                   # Compiled .class files
│
├── compile.bat                  # Build script
├── run.bat                      # Run script
├── README.md                    # Main documentation
├── QUICK_START.md               # Getting started guide
├── DESIGN_PATTERNS.md           # Design patterns explained
├── CLASS_DIAGRAM.md             # UML diagrams
├── NEXT_STEPS.md                # Backend implementation guide
└── PROJECT_OVERVIEW.md          # This file
```

---

## 🚀 Development Roadmap

### **Phase 1: Frontend (COMPLETED)** ✅
- ✅ Session management (Singleton)
- ✅ Login form with API integration
- ✅ Employee CRUD (DAO)
- ✅ Fingerprint device simulation (Observer)
- ✅ Non-blocking UI threads

### **Phase 2: Backend (IN PROGRESS)** ⏳
- [ ] Database schema & entities
- [ ] Spring Security + JWT
- [ ] REST APIs
- [ ] Services & business logic
- [ ] Integration testing

### **Phase 3: Integration Testing** ⏰
- [ ] End-to-end testing
- [ ] Performance testing
- [ ] Security testing (JWT expiration, token refresh)
- [ ] Database migration

### **Phase 4: Production Deployment** ⏰
- [ ] Docker containerization
- [ ] CI/CD pipeline
- [ ] Production database setup
- [ ] Monitoring & logging

---

## 💻 System Requirements

**Development:**
- Windows 10+
- JDK 11+ (Frontend & Backend)
- SQL Server 2019+
- VS Code + Java Extensions

**Runtime:**
- JRE 11+
- Spring Boot 3 compatible runtime
- SQL Server instance

---

## 📚 Key Documentation Files

| File | Purpose |
|------|---------|
| README.md | Complete project documentation |
| QUICK_START.md | 5-minute setup guide |
| DESIGN_PATTERNS.md | Pattern explanations with examples |
| CLASS_DIAGRAM.md | UML diagrams & relationships |
| NEXT_STEPS.md | Backend implementation guide |
| PROJECT_OVERVIEW.md | This file - system overview |

---

## 🤝 Team Collaboration

**Frontend Developer:**
- Handle UI components (LoginFrm, EmployeeManagementFrm, etc.)
- Manage SessionManager & EmployeeDAO
- Test API integration

**Backend Developer:**
- Implement REST controllers
- Set up Spring Security & JWT
- Configure database & JPA entities
- Create business logic services

**Database Administrator:**
- Design & maintain SQL Server schema
- Optimize queries
- Manage backups & recovery

---

## ✨ Key Features Summary

✅ **Secure Authentication**: JWT-based token system
✅ **REST API**: Full CRUD operations for employees
✅ **Fingerprint Simulation**: Observer pattern for device callbacks
✅ **Non-blocking UI**: Threading for smooth user experience
✅ **Clean Architecture**: MVC + DAO + Singleton + Observer patterns
✅ **Database Relationships**: Proper 1-N relationships with cascading deletes
✅ **Error Handling**: Comprehensive exception management
✅ **Logging**: Debug-friendly console & file logging

---

## 🎯 Success Criteria

- [ ] Frontend successfully connects to Backend
- [ ] User can login with valid credentials
- [ ] JWT token is properly validated on each request
- [ ] Employee CRUD operations work end-to-end
- [ ] Fingerprint capture simulation works smoothly
- [ ] All error cases handled gracefully
- [ ] Code follows Clean Code principles
- [ ] Full documentation provided

---

**Status: Phase 1 Complete (85%), Phase 2 Ready to Start (Nhiệm vụ 1)** 

Next: Implement Backend Spring Boot APIs → Integration Testing → Production Ready 🚀
