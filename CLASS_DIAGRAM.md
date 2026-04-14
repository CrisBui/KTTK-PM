# 📊 Class Diagram - Frontend Architecture

## 1. Overall Architecture Diagram

```
┌────────────────────────────────────────────────────────────────┐
│                      FRONTEND APPLICATION                      │
│                   (Java Swing Desktop)                          │
└────────────────────────────────────────────────────────────────┘
           │                    │                    │
           ▼                    ▼                    ▼
    ┌─────────────┐      ┌──────────────┐    ┌─────────────────┐
    │  UI Layer   │      │Service Layer │    │ Device Layer    │
    ├─────────────┤      ├──────────────┤    ├─────────────────┤
    │ LoginFrm    │      │SessionManager│    │ DeviceHelper    │
    │ Employee    │      │              │    │ (Singleton)     │
    │ Management  │      │ (Singleton)  │    │                 │
    │ Frm         │      │              │    │ FingerprintList │
    └─────────────┘      └──────────────┘    │ ener (Interface)│
           │                    │             └─────────────────┘
           │                    │
           │       ┌────────────┘
           │       │
           ▼       ▼
    ┌──────────────────────┐
    │   DAO Layer          │
    ├──────────────────────┤
    │  EmployeeDAO         │
    │  - login()           │
    │  - getAllEmployees() │
    │  - createEmployee()  │
    │  - updateEmployee()  │
    │  - deleteEmployee()  │
    └──────────────────────┘
           │
           ▼
    ┌──────────────────────┐
    │  Backend API         │
    │  (Spring Boot)       │
    │  http://localhost    │
    │  :8080/api           │
    └──────────────────────┘
```

---

## 2. Detailed Class Relationships

```
                    ┌─────────────────────────┐
                    │   <<interface>>         │
                    │FingerprintListener      │
                    ├─────────────────────────┤
                    │+ onCaptureSuccess()     │
                    │+ onCaptureFailed()      │
                    │+ onCaptureWaiting()     │
                    └─────────────────────────┘
                                 △
                                 │ implements
                    ┌────────────┴──────────────┐
                    │                          │
        ┌───────────────────────┐  ┌───────────────────────┐
        │    LoginFrm           │  │EmployeeManagementFrm │
        ├───────────────────────┤  ├───────────────────────┤
        │ - employeeDAO         │  │ - employeeDAO         │
        │ - lblStatus           │  │ - deviceHelper        │
        │ - txtUsername         │  │ - tableEmployees      │
        │ - txtPassword         │  │ - lblFingerprintStatus│
        ├───────────────────────┤  ├───────────────────────┤
        │ + handleLogin()       │  │ + loadEmployees()     │
        │ + handleReset()       │  │ + showAddDialog()     │
        │ + main()              │  │ + startFingerprintCap │
        └───────────────────────┘  └───────────────────────┘
                    │                          △
                    │ uses                     │ uses
                    │                          │
                    └──────────────┬───────────┘
                                   │
                    ┌──────────────┴──────────────┐
                    │                            │
        ┌─────────────────────────┐   ┌──────────────────────┐
        │  SessionManager         │   │  DeviceHelper        │
        │  <<Singleton>>          │   │  <<Singleton>>       │
        ├─────────────────────────┤   ├──────────────────────┤
        │ - instance (static)     │   │ - instance (static)  │
        │ - jwtToken              │   │ - listeners          │
        │ - username              │   │ - captureThread      │
        │ - role                  │   │ - isCapturing        │
        ├─────────────────────────┤   ├──────────────────────┤
        │ + getInstance()         │   │ + getInstance()      │
        │ + setJwtToken()         │   │ + addListener()      │
        │ + getJwtToken()         │   │ + removeListener()   │
        │ + getAuthHeaderValue()  │   │ + requestCapture()   │
        │ + isLoggedIn()          │   │ + cancelCapture()    │
        │ + logout()              │   └──────────────────────┘
        └─────────────────────────┘           │
                    △                         │
                    │ stores JWT              │ uses
                    │                         │
                    └─────────────┬───────────┘
                                  │
                    ┌─────────────┴──────────────┐
                    │                            │
        ┌─────────────────────────┐   ┌──────────────────────┐
        │   EmployeeDAO           │   │  Model Layer (DTOs)  │
        ├─────────────────────────┤   ├──────────────────────┤
        │ - httpClient (static)   │   │                      │
        │ - gson (static)         │   │ - LoginRequest       │
        │ - API_BASE_URL          │   │ - LoginResponse      │
        ├─────────────────────────┤   │ - NhanVien          │
        │ + login()               │   │ - MauVanTay         │
        │ + getAllEmployees()     │   │                      │
        │ + getEmployeeById()     │   └──────────────────────┘
        │ + createEmployee()      │
        │ + updateEmployee()      │
        │ + deleteEmployee()      │
        └─────────────────────────┘
                    │
                    │ calls (HttpClient)
                    ▼
        ┌──────────────────────────────┐
        │    Backend HTTP API          │
        │  POST /api/auth/login        │
        │  GET  /api/employees/        │
        │  GET  /api/employees/{id}    │
        │  POST /api/employees/        │
        │  PUT  /api/employees/{id}    │
        │  DEL  /api/employees/{id}    │
        └──────────────────────────────┘
```

---

## 3. Data Models (DTOs)

```
┌──────────────────────────────────┐
│    LoginRequest                  │
├──────────────────────────────────┤
│ - username: String               │
│ - password: String               │
├──────────────────────────────────┤
│ + getters/setters                │
└──────────────────────────────────┘

        │ (request to API)
        ▼

┌──────────────────────────────────┐
│    LoginResponse                 │
├──────────────────────────────────┤
│ - token: String                  │
│ - username: String               │
│ - role: String                   │
│ - message: String                │
├──────────────────────────────────┤
│ + getters/setters                │
└──────────────────────────────────┘

        │ (stored in SessionManager)
        ▼

┌──────────────────────────────────┐
│    NhanVien                      │
├──────────────────────────────────┤
│ - id: Long                       │
│ - maNhanVien: String             │
│ - hoTen: String                  │
│ - ngaySinh: LocalDate            │
│ - gioiTinh: String (NAM/NỮ)      │
│ - phongBanId: Long               │
│ - tenPhongBan: String            │
│ - chucVuId: Long                 │
│ - tenChucVu: String              │
│ - mauVanTayList: List<MauVanTay>│
├──────────────────────────────────┤
│ + getters/setters                │
│ + toString()                     │
└──────────────────────────────────┘
        │ 1..*
        │ contains
        ▼
┌──────────────────────────────────┐
│    MauVanTay                     │
├──────────────────────────────────┤
│ - id: Long                       │
│ - viTriNgonTay: String           │
│   (THUMB/INDEX/MIDDLE/RING/PINKY)│
│ - duongDanAnh: String (File path)│
│ - ngayThuThap: LocalDate         │
│ - nhanVienId: Long (FK)          │
├──────────────────────────────────┤
│ + getters/setters                │
│ + toString()                     │
└──────────────────────────────────┘
```

---

## 4. Method Call Sequence Diagram

### Login Flow
```
User input (Form)
    │
    ▼
LoginFrm.handleLogin()  (Main Thread - Input handling)
    │
    └─→ Thread.start() ─────────────────────────────┐
                                                     │ (Worker Thread)
                                                     ▼
        EmployeeDAO.login(username, password)
            │
            └─→ HttpClient.send(POST /api/auth/login)
                    │
                    └─→ Backend validates
                            │
                            └─→ Response: {token, username, role}
                                    │
                                    ▼
                    SessionManager.setJwtToken(token)  ← Singleton stores token
                    SessionManager.setUsername(username)
                    SessionManager.setRole(role)
                            │
                            ▼
        SwingUtilities.invokeLater()  ←─────────────┐ (Back to Main Thread)
            │
            └─→ Update UI (show success message)
                    │
                    └─→ Dispose LoginFrm
                        Open EmployeeManagementFrm
```

### Fetch Employees Flow
```
EmployeeManagementFrm.loadEmployees()  (Main Thread)
    │
    └─→ Thread.start() ───────────────────────────┐
                                                   │ (Worker Thread)
                                                   ▼
        EmployeeDAO.getAllEmployees()
            │
            ├─→ SessionManager.getInstance().getAuthorizationHeader()
            │       └─→ Returns: "Bearer eyJhbGci..."
            │
            └─→ HttpClient.send(GET /api/employees/)
                with Header: Authorization: Bearer <token>
                    │
                    └─→ Backend validates JWT
                            │
                            └─→ Response: List<NhanVien>
                                    │
                                    ▼
            Gson.fromJson() → List<NhanVien>
                │
                ▼
        SwingUtilities.invokeLater() ←──────────┐ (Back to Main Thread)
            │
            └─→ tableModel.setRowCount(0)
                tableModel.addRow() for each employee
                Table refreshes
```

### Fingerprint Capture Flow
```
EmployeeManagementFrm.startFingerprintCapture()  (Main Thread)
    │
    ├─→ DeviceHelper.getInstance().addListener(this)
    │       └─→ Registers form as observer
    │
    └─→ DeviceHelper.requestCapture()  ─────────────────────┐
                                                             │ (Worker Thread)
                                                             ▼
        Thread.sleep(2000)  ← Giả lập quét 2 giây
            │
            ▼
        generateMockImagePath()
            │
            ▼
        notifyOnCaptureSuccess(imagePath)
            │
            ├─→ (loop for each listener)
            │   FingerprintListener.onCaptureSuccess(imagePath)
            │       │
            │       ▼ (calls for EmployeeManagementFrm)
            │   SwingUtilities.invokeLater() ←─────────────┐ (Main Thread)
            │       │
            │       └─→ lblFingerprintStatus.setText(imagePath)
            │           addLog("[OK] Vân tay quét thành công!")
            │           Update UI
            │
            └─→ End
```

---

## 5. Dependency Injection (Implicit)

```
App.main()
    │
    ▼
LoginFrm()  ← reads SessionManager.getInstance()
    │
    ├─→ internally creates EmployeeDAO()
    │
    └─→ EmployeeDAO internally uses:
        ├─ HttpClient.newHttpClient() (static)
        ├─ Gson() (for serialization)
        └─ SessionManager.getInstance() (for JWT)

After login success:
    ↓
EmployeeManagementFrm()  ← reads SessionManager.getInstance()
    │
    ├─→ internally creates EmployeeDAO()
    │
    └─→ DeviceHelper.getInstance()
        └─→ addListener(this) (register as observer)
```

---

## 6. Class Responsibility Matrix

| Class | Responsibility | Dependency |
|-------|---------------|----|
| **LoginFrm** | UI - Collect credentials | EmployeeDAO, SessionManager |
| **EmployeeManagementFrm** | UI - Display employees, capture fingerprint | EmployeeDAO, DeviceHelper, SessionManager |
| **SessionManager** | Store JWT Token + User info | None |
| **EmployeeDAO** | API communication with backend | HttpClient, Gson, SessionManager |
| **DeviceHelper** | Mock fingerprint scanner | FingerprintListener |
| **FingerprintListener** | Callback interface | DeviceHelper |
| **Model Classes** | Data transfer | None |

---

## 7. Thread Hierarchy

```
Main Thread (Swing Event Dispatch Thread)
    │
    ├─→ LoginFrm (UI components)
    │       │
    │       └─→ New Thread: API login call
    │               │
    │               └─→ SwingUtilities.invokeLater() → Back to Main
    │
    ├─→ EmployeeManagementFrm (UI components)
    │       │
    │       ├─→ New Thread: Load employees
    │       │       │
    │       │       └─→ SwingUtilities.invokeLater() → Back to Main
    │       │
    │       └─→ DeviceHelper.requestCapture()
    │               │
    │               └─→ New Thread: Mock capture (2 seconds)
    │                       │
    │                       └─→ Callback invokes
    │                           SwingUtilities.invokeLater()
    │                           → Back to Main
    │
    └─→ Other Swing components...
```

---

**Mối quan hệ giữa các classes tuân theo các original Design Patterns** 🏗️
