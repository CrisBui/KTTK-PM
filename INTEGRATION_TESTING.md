# Integration & End-to-End Testing Guide

This guide covers full integration between Frontend (Java Swing) and Backend (Spring Boot REST API).

## 🎯 Goal
Test complete system workflow: **Login → Fetch Employees → Create Employee → Add Fingerprints → Update → Delete**

---

## 📋 Pre-Integration Checklist

### ✅ Backend Requirements
- [ ] Java 21 installed
- [ ] Maven 3.8+ installed
- [ ] SQL Server 2019+ installed and running
- [ ] Database KTTK_PM created with schema
- [ ] Backend compiles successfully (`mvn clean package`)
- [ ] Backend starts on port 8080

### ✅ Frontend Requirements
- [ ] Java 21 installed
- [ ] Gson library downloaded (frontend/lib/gson-2.10.1.jar)
- [ ] Frontend compiles successfully (`.\compile.bat`)
- [ ] Frontend runs without errors

---

## 🚀 Integration Workflow

### Step 1: Setup SQL Server Database

**Open SQL Server Management Studio (SSMS):**

```sql
-- Paste content from: backend/database_schema.sql
-- This creates:
-- - Database: KTTK_PM
-- - Tables: QuanLy, PhongBan, ChucVu, NhanVien, MauVanTay
-- - Admin user: admin / admin123
-- - Sample data: 3 employees, 3 fingerprints
```

**Or use PowerShell:**
```powershell
sqlcmd -S localhost -U sa -P YourPassword123 -i backend/database_schema.sql
```

**Verify:**
```sql
USE KTTK_PM;
SELECT COUNT(*) FROM QuanLy;       -- Should return 1
SELECT COUNT(*) FROM NhanVien;     -- Should return 3
SELECT COUNT(*) FROM MauVanTay;    -- Should return 3
```

### Step 2: Build Backend

```powershell
cd backend
mvn clean package -DskipTests
```

**Output**: `backend/target/kttk-backend-1.0.0.jar`

### Step 3: Start Backend Server

**Option 1: PowerShell**
```powershell
.\run_backend.ps1
```

**Option 2: Maven**
```powershell
cd backend
mvn spring-boot:run
```

**Expected Output**:
```
=================================================
  KTTK Backend Started on http://localhost:8080
  API Base: http://localhost:8080/api/
=================================================
```

**Verify Backend is Running**:
- Open Postman or browser
- Request: `http://localhost:8080/api/auth/login`
- Should receive a proper response (not connection refused)

### Step 4: Compile Frontend

```powershell
.\compile.bat
```

**Or PowerShell**:
```powershell
cd frontend
javac -encoding UTF-8 -d build -cp "lib/*" src/com/kttk/**/*.java
```

### Step 5: Run Frontend

```powershell
.\run.bat
```

**Or PowerShell**:
```powershell
cd frontend
java -cp "build;lib/*" com.kttk.App
```

**Frontend Window Opens**: Login screen should appear

---

## 🧪 Integration Test Cases

### Test Case 1: Login (Authentication)

**Frontend Action**:
1. Open Frontend app
2. Enter: Username = `admin`, Password = `admin123`
3. Click: "Đăng nhập" (Login)

**Expected Result**:
```
✓ Login successful
✓ JWT token received and stored in SessionManager
✓ Screen transitions to EmployeeManagementFrm
✓ Employee list loads automatically
```

**Backend Log**:
```
[2024-xx-xx] INFO: User 'admin' logged in successfully
Response: {
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "username": "admin",
  "role": "ROLE_ADMIN"
}
```

---

### Test Case 2: Fetch Employees (Read)

**Frontend Action**:
1. After successful login
2. EmployeeManagementFrm opens
3. Table displays all employees automatically

**Expected Result**:
```
✓ GET /api/employees called with Bearer token
✓ 3 employees loaded:
  - NV001 - Nguyễn Văn A (Phòng đăng ký)
  - NV002 - Trần Thị B (Phòng bảo vệ)
  - NV003 - Lê Văn C (Phòng hành chính)
✓ Table displays with columns: maNhanVien, hoTen, tenPhongBan, tenChucVu
```

**Backend Log**:
```
[2024-xx-xx] GET /api/employees
Authorization: Bearer eyJhbGc...
Response: [
  {
    "maNhanVien": "NV001",
    "hoTen": "Nguyễn Văn A",
    ...
  }
]
```

---

### Test Case 3: Create New Employee (Create)

**Frontend Action**:
1. Click "Thêm Nhân viên mới" (Add New Employee) button
2. Fill form:
   - Mã: `NV004`
   - Tên: `Hoàng Văn E`
   - Ngày sinh: `1996-07-20`
   - Giới tính: `Nam`
   - Phòng: `Phòng đăng ký` (select from dropdown)
   - Chức vụ: `Nhân viên` (select from dropdown)
3. Click "Lưu" (Save)

**Expected Result**:
```
✓ POST /api/employees called with employee data
✓ New employee created in database
✓ Table refreshes automatically
✓ New employee appears in list
✓ Success message shown
```

**Backend Log**:
```
POST /api/employees
Authorization: Bearer eyJhbGc...
Request Body:
{
  "maNhanVien": "NV004",
  "hoTen": "Hoàng Văn E",
  "ngaySinh": "1996-07-20",
  "gioiTinh": "Nam",
  "phongBanId": 1,
  "chucVuId": 2
}
Response: 201 Created
{
  "id": 4,
  "maNhanVien": "NV004",
  ...
}
```

---

### Test Case 4: Add Fingerprint (Create Related Data)

**Frontend Action**:
1. Select employee `NV004` from table
2. Click "Chụp vân tay" (Capture Fingerprint)
3. DeviceHelper mock device simulates capture:
   - UI shows "Đang chụp..." message
   - After 2 seconds: "Lưu thành công!" appears
   - Refresh table to see fingerprint added

**Expected Result**:
```
✓ Mock fingerprint capture succeeds
✓ POST /api/employees/{employeeId}/fingerprints called
✓ Fingerprint saved to database with:
  - viTriNgonTay: [selected finger]
  - duongDanAnh: [mock path]
  - ngayThuThap: [current time]
  - nhanVienId: 4
✓ UI confirms: "Vân tay đã được lưu"
```

**Backend Log**:
```
POST /api/employees/4/fingerprints
Authorization: Bearer eyJhbGc...
Request Body:
{
  "viTriNgonTay": "Trái_CaiTay",
  "duongDanAnh": "fingerprints/NV004_left_thumb.jpg"
}
Response: 201 Created
```

---

### Test Case 5: Update Employee (Update)

**Frontend Action**:
1. Double-click employee `NV004` in table (or click Edit button)
2. Change field: Tên = `Hoàng Văn E - Updated`
3. Click "Cập nhật" (Update)

**Expected Result**:
```
✓ PUT /api/employees/4 called
✓ Employee record updated in database
✓ Table refreshes
✓ Updated name appears in table
```

**Backend Log**:
```
PUT /api/employees/4
Authorization: Bearer eyJhbGc...
Response: 200 OK
```

---

### Test Case 6: Delete Employee (Delete)

**Frontend Action**:
1. Select employee `NV004`
2. Click "Xóa" (Delete) button
3. Confirm deletion in dialog

**Expected Result**:
```
✓ DELETE /api/employees/4 called
✓ Employee deleted from database
✓ Cascading delete: All fingerprints for NV004 also deleted
✓ Table refreshes - NV004 no longer visible
✓ Now only 3 employees in list
```

**Backend Log**:
```
DELETE /api/employees/4
Authorization: Bearer eyJhbGc...
Response: 200 OK
```

---

### Test Case 7: Session Timeout (403 Unauthorized)

**Frontend Action**:
1. Wait 24+ hours (or manually edit SessionManager to simulate expired token)
2. Try to fetch employees

**Expected Result**:
```
✓ Backend returns 401 Unauthorized
✓ Frontend catches error in EmployeeDAO
✓ SessionManager clears token
✓ User automatically redirected to LoginFrm
✓ Message: "Session expired. Please login again"
```

---

### Test Case 8: Invalid Credentials (401 Unauthorized)

**Frontend Action**:
1. Restart app
2. Enter: Username = `admin`, Password = `wrongpassword`
3. Click "Đăng nhập"

**Expected Result**:
```
✓ Backend returns 401 Unauthorized
✓ Frontend shows error: "Invalid credentials"
✓ User remains on login screen
✓ Can retry with correct credentials
```

---

## 🔍 Debugging Integration Issues

### Issue: "Cannot get a connection, pool error"

**Cause**: SQL Server not running or database doesn't exist

**Solution**:
```powershell
# Start SQL Server (if using LocalDB)
sqllocaldb start mssqllocaldb

# Or check if running
sqllocaldb info mssqllocaldb

# Create database
sqlcmd -S localhost -U sa -P YourPassword123 -i backend/database_schema.sql
```

---

### Issue: "401 Unauthorized" for all requests

**Cause**: JWT token missing or invalid

**Solution**:
1. Check SessionManager in Frontend stores token correctly
2. Verify Bearer token format: `Authorization: Bearer <token>`
3. Check JWT secret matches in application.properties
4. Re-login to get fresh token

---

### Issue: "CORS error" in Frontend

**Cause**: Cross-Origin Resource Sharing issue

**Solution**: Already handled in SecurityConfig.java. If still issues:
```java
// Check SecurityConfig has CORS enabled:
configuration.setAllowedOrigins(Arrays.asList("*"));
```

---

### Issue: "Employee not found" error

**Cause**: Employee ID doesn't exist or was deleted

**Solution**:
1. Check employee ID exists in database
2. Refresh employee list before updating/deleting
3. Use SQL to verify: `SELECT * FROM NhanVien WHERE id = X`

---

### Issue: Frontend can't connect to Backend

**Cause**: Backend not running on port 8080

**Solution**:
```powershell
# Check if port 8080 is open
netstat -an | findstr 8080

# Check if backend process is running
Get-Process java

# Restart backend
.\run_backend.ps1
```

---

## 📊 Database Verification During Testing

**After each test, verify database state:**

```sql
USE KTTK_PM;

-- Check employees
SELECT * FROM NhanVien;

-- Check fingerprints
SELECT m.*, n.hoTen FROM MauVanTay m
JOIN NhanVien n ON m.nhanVienId = n.id;

-- Check login history (if audit logging added)
SELECT * FROM QuanLy;
```

---

## 🎉 Success Criteria

✅ All test cases pass  
✅ Frontend displays data correctly  
✅ CRUD operations work end-to-end  
✅ JWT authentication functions  
✅ Error handling graceful  
✅ UI remains responsive during API calls  
✅ Database maintains data integrity  
✅ No console errors or warnings  

---

## 📝 Performance Tips

1. **For slow API responses**: Check SQL Server indices on frequently queried columns
2. **For UI lag**: Verify DeviceHelper thread doesn't block UI (use SwingUtilities)
3. **For connection pooling**: Adjust spring.datasource.hikari properties if needed

---

## 🚀 Next Steps After Integration Testing

1. **Deploy Backend**: Package as Docker container or deploy to Azure/AWS
2. **Performance Testing**: Use Apache JMeter for load testing
3. **Security Hardening**: Add additional validation and encryption
4. **Production Database**: Link to production SQL Server instance
5. **Monitoring**: Setup ELK stack for logs and monitoring
6. **User Documentation**: Create user manual for end-users

---

## 📞 Support

For issues during integration:
1. Check Backend logs: `mvn spring-boot:run` console output
2. Check Frontend console: System.out.println statements
3. Use Postman to test REST endpoints directly
4. Verify database schema matches expected structure
5. Review `BACKEND_README.md` for detailed API documentation

**Happy Testing! 🎊**
