# 🎓 Design Patterns - Nhiệm vụ 2 (Frontend)

## 1. Singleton Pattern

### **SessionManager.java**

**Mục đích**: Đảm bảo chỉ có **1 instance duy nhất** của SessionManager xuyên suốt vòng đời app.

**Cách thực hiện**:
```java
public class SessionManager {
    // Biến static giữ instance duy nhất
    private static SessionManager instance;
    
    // Constructor PRIVATE - ngăn khởi tạo bên ngoài
    private SessionManager() {
        this.jwtToken = null;
    }
    
    // Method lấy instance (Thread-safe)
    public static synchronized SessionManager getInstance() {
        if (instance == null) {
            instance = new SessionManager();
        }
        return instance;
    }
}
```

**Cách sử dụng**:
```java
// Lần 1
SessionManager mgr1 = SessionManager.getInstance();
mgr1.setJwtToken("token123");

// Lần 2 (cùng instance)
SessionManager mgr2 = SessionManager.getInstance();
System.out.println(mgr2.getJwtToken()); // "token123"

// mgr1 == mgr2 (cùng 1 object)
assert mgr1 == mgr2;
```

**Lợi ích**:
- ✅ Toàn app dùng chung 1 JWT Token
- ✅ Tránh duplicate instance
- ✅ Control truy cập từ mọi nơi
- ✅ Thread-safe (synchronized keyword)

---

### **DeviceHelper.java**

**Mục đích**: Đảm bảo chỉ có **1 thiết bị vân tay ảo** duy nhất.

**Cách thực hiện**: Giống như SessionManager (constructor private, getInstance() synchronized)

**Cách sử dụng**:
```java
// Từ Form 1
DeviceHelper device1 = DeviceHelper.getInstance();
device1.addListener(listener1);

// Từ Form 2 (cùng device)
DeviceHelper device2 = DeviceHelper.getInstance();
device2.requestCapture(); // Không tạo thiết bị mới

// device1 == device2
assert device1 == device2;
```

**Lợi ích**:
- ✅ Giả lập 1 thiết bị vân tay duy nhất
- ✅ Tránh conflict nếu có nhiều form cùng gọi

---

## 2. Observer Pattern

### **DeviceHelper + FingerprintListener.java**

**Mục đích**: Khi thiết bị vân tay quét xong, **tự động thông báo** cho tất cả các listeners đang quan tâm.

**Cách thực hiện**:

**Step 1: Định nghĩa interface Observer**
```java
public interface FingerprintListener {
    void onCaptureSuccess(String imagePath);
    void onCaptureFailed(String errorMessage);
    void onCaptureWaiting();
}
```

**Step 2: Subject (Observable) quản lý danh sách listeners**
```java
public class DeviceHelper {
    private List<FingerprintListener> listeners = new ArrayList<>();
    
    // Đăng ký listener
    public void addListener(FingerprintListener listener) {
        if (!this.listeners.contains(listener)) {
            this.listeners.add(listener);
        }
    }
    
    // Hủy listener
    public void removeListener(FingerprintListener listener) {
        this.listeners.remove(listener);
    }
    
    // Thông báo cho toàn bộ listeners
    private void notifyOnCaptureSuccess(String imagePath) {
        for (FingerprintListener listener : this.listeners) {
            listener.onCaptureSuccess(imagePath);
        }
    }
}
```

**Step 3: UI Forms triển khai FingerprintListener**
```java
public class EmployeeManagementFrm extends JFrame implements FingerprintListener {
    
    public EmployeeManagementFrm() {
        // Đăng ký form này là listener
        DeviceHelper.getInstance().addListener(this);
    }
    
    @Override
    public void onCaptureSuccess(String imagePath) {
        // Cập nhật UI: hiển thị ảnh vân tay
        lblStatus.setText("Vân tay quét: " + imagePath);
    }
}
```

**Flow nhận sự kiện**:
```
┌─────────────────────────────────┐
│ DeviceHelper.requestCapture()   │
└──────────────┬──────────────────┘
               │
               │ (Thread riêng, chờ 2 giây)
               │
┌──────────────▼──────────────────┐
│ notifyOnCaptureSuccess()         │
│ (Gọi toàn bộ listeners)          │
└──────────────┬──────────────────┘
               │
        ┌──────┴──────┐
        │             │
        ▼             ▼
   LoginFrm   EmployeeManagementFrm
  onCapture  onCaptureSuccess()
  Success()   (update UI)
```

**Lợi ích**:
- ✅ Loose coupling: DeviceHelper không biết ai là listener
- ✅ Scalable: Có thể add nhiều listeners khác nhau
- ✅ Non-blocking: UI không đơ khi quét vân tay
- ✅ Tái sử dụng: LoginFrm, EmployeeManagementFrm, Form khác đều có thể implement FingerprintListener

---

## 3. DAO Pattern (Data Access Object)

### **EmployeeDAO.java**

**Mục đích**: **Tập trung toàn bộ logic gọi API** ở 1 class riêng.

**Cách thực hiện**:
```java
public class EmployeeDAO {
    private static final String API_BASE_URL = "http://localhost:8080/api";
    private static final HttpClient httpClient = HttpClient.newHttpClient();
    private static final Gson gson = new Gson();
    
    // CRUD methods
    public LoginResponse login(String username, String password) { ... }
    public List<NhanVien> getAllEmployees() { ... }
    public NhanVien getEmployeeById(Long id) { ... }
    public NhanVien createEmployee(NhanVien nv) { ... }
    public NhanVien updateEmployee(Long id, NhanVien nv) { ... }
    public boolean deleteEmployee(Long id) { ... }
}
```

**Cách sử dụng**:
```java
EmployeeDAO dao = new EmployeeDAO();

// Gọi API
NhanVien employee = dao.getEmployeeById(1L);

// Bên trong DAO, tự động:
// 1. Kiểm tra JWT Token (SessionManager.getInstance().getJwtToken())
// 2. Dính kèm Authorization header
// 3. Gọi HttpClient
// 4. Parse JSON response
// 5. Return object
```

**Lợi ích**:
- ✅ **Separation of Concerns**: UI không trực tiếp gọi HTTP
- ✅ **Reusability**: DAO dùng được từ nhiều Form
- ✅ **Maintainability**: Thay đổi API URL chỉ cần sửa 1 chỗ
- ✅ **Testability**: Dễ dàng mock DAO để unit test UI

**Mối liên kết với SessionManager**:
```java
// Bên trong EmployeeDAO.getAllEmployees()
String authHeader = SessionManager.getInstance().getAuthorizationHeader();
// returns: "Bearer eyJhbGci..."

HttpRequest request = HttpRequest.newBuilder()
    .uri(URI.create(API_BASE_URL + "/employees/"))
    .header("Authorization", authHeader)  ← JWT Token tự động dính vô đây
    .GET()
    .build();
```

---

## 4. Model-View-Controller (MVC) Architecture

**Cấu trúc phân tầng**:
```
Model Layer (DTOs)
    │
    ├── LoginRequest, LoginResponse
    ├── NhanVien, MauVanTay
    └── SessionManager (quản lý state)

View Layer (Swing UI)
    │
    ├── LoginFrm
    └── EmployeeManagementFrm

Service Layer (Business Logic)
    │
    ├── EmployeeDAO (gọi API)
    └── DeviceHelper (mô phỏng thiết bị)
```

**Data Flow**:
```
User input (Form)
        │
        ▼
EmployeeManagementFrm button click
        │
        ▼
EmployeeDAO.createEmployee(nv)
        │
        ▼
HttpClient.send(POST request)
        │
        ▼
Backend giải quyết
        │
        ▼
Response → Gson parse → NhanVien
        │
        ▼
Update UI table
```

---

## 5. Thread Pattern

### **Non-blocking UI (AsyncTask)**

**Problem**: 
```
Nếu gọi HttpClient trên main thread → UI đơ 2-3 giây
```

**Solution**: Gọi trên Thread riêng
```java
// Trong LoginFrm.handleLogin()
new Thread(() -> {
    // Gọi API trên thread này (không đơ UI chính)
    LoginResponse response = employeeDAO.login(username, password);
    
    // Cập nhật UI trên main thread
    SwingUtilities.invokeLater(() -> {
        lblStatus.setText("Đăng nhập thành công!");
    });
}).start();
```

### **DeviceHelper Mock Capture (2-second delay)**

```java
this.captureThread = new Thread(() -> {
    try {
        // Giả lập: chờ 2 giây
        Thread.sleep(2000);
        
        // Thông báo listeners
        notifyOnCaptureSuccess(generateMockImagePath());
    } catch (InterruptedException e) {
        notifyOnCaptureFailed("Bị gián đoạn");
    }
});

this.captureThread.setPriority(Thread.MIN_PRIORITY);  // Low priority
this.captureThread.start();
```

**Lợi ích**:
- ✅ UI luôn responsive
- ✅ Thiết bị vân tay "quét" trên background
- ✅ Callback tự động cập nhật UI khi xong

---

## 6. Factory Pattern (Implicit)

**SessionManager & DeviceHelper đều sử dụng getInstance() như 1 Factory method**:

```java
// Thay vì: new SessionManager() ← PRIVATE Constructor
// Dùng: SessionManager.getInstance() ← Controlled creation

// instanceof của factory được đảm bảo:
// 1. Là Singleton
// 2. Đã khởi tạo đúng
// 3. Thread-safe
```

---

## Tóm tắt Design Patterns

| Pattern | Class | Mục đích |
|---------|-------|---------|
| **Singleton** | SessionManager, DeviceHelper | Một instance duy nhất |
| **Observer** | FingerprintListener, DeviceHelper | Notify multiple listeners |
| **DAO** | EmployeeDAO | Centralize data access |
| **MVC** | LoginFrm, EmployeeManagementFrm, DTOs | Separation of concerns |
| **Threading** | DeviceHelper, DAO calls | Non-blocking UI |
| **Factory** | getInstance() | Controlled object creation |

---

## Ưu điểm tổng hợp

✅ **Clean Architecture**: Code dễ hiểu, bảo trì, mở rộng
✅ **Reusability**: DAO, DeviceHelper dùng từ form khác
✅ **Testability**: Dễ mock để unit test
✅ **Scalability**: Thêm Form mới mà không ảnh hưởng cũ
✅ **Thread Safety**: SessionManager, DeviceHelper synchronized
✅ **Non-blocking UI**: HTTP calls, Device simulation chạy async

---

**Design Patterns này là tiêu chuẩn cho Java Desktop Applications** 🚀
