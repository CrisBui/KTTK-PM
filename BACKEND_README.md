# KTTK Backend - Spring Boot REST API

Backend REST API service cho hệ thống kiểm tra an ninh bằng vân tay (Fingerprint Security System).

## 📋 Yêu cầu

- **Java**: 21+
- **Maven**: 3.8+
- **SQL Server**: 2019+ (local hoặc remote)
- **IDE**: IntelliJ IDEA / VS Code

## ⚙️ Cấu hình

### 1. Database Setup

**Bước 1**: Mở SQL Server Management Studio

**Bước 2**: Chạy script để tạo database:
```sql
-- File: backend/database_schema.sql
```

**Hoặc**: Dùng PowerShell:
```powershell
sqlcmd -S localhost -U sa -P YourPassword123 -i backend/database_schema.sql
```

### 2. Cấu hình Application Properties

File: `backend/src/main/resources/application.properties`

```properties
# Database
spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=KTTK_PM;TrustServerCertificate=true
spring.datasource.username=sa
spring.datasource.password=YourPassword123

# JWT
app.jwt.secret=MyVeryLongSecretKeyThatIsAtLeast256BitsForHS256AlgorithmJWTTokenGenerationKTTK2024
app.jwt.expiration=86400000  # 24 hours

# Server
server.port=8080
```

### 3. Maven Dependencies

Các dependencies đã cấu hình sẵn trong `pom.xml`:
- Spring Boot 3.2.3
- Spring Security
- Spring Data JPA
- jjwt 0.12.3 (JWT library)
- mssql-jdbc 12.4.0 (SQL Server driver)
- Lombok (annotation processing)

## 🚀 Build & Run

### Build Backend (Maven)
```bash
cd backend
mvn clean package
```

Output: `backend/target/kttk-backend-1.0.0.jar`

### Run Backend
```bash
# Option 1: Maven
cd backend
mvn spring-boot:run

# Option 2: Java JAR
java -jar backend/target/kttk-backend-1.0.0.jar

# Option 3: PowerShell
.\run_backend.ps1
```

**Expected Output**:
```
=================================================
  KTTK Backend Started on http://localhost:8080
  API Base: http://localhost:8080/api/
=================================================
```

## 📡 API Endpoints

### Authentication (PUBLIC)

**Login**
```
POST /api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}

Response:
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "username": "admin",
  "role": "ROLE_ADMIN"
}
```

### Employees (PROTECTED - Requires JWT Bearer Token)

**Get All Employees**
```
GET /api/employees
Authorization: Bearer <token>
```

**Get Employee by ID**
```
GET /api/employees/{id}
Authorization: Bearer <token>
```

**Create Employee**
```
POST /api/employees
Authorization: Bearer <token>
Content-Type: application/json

{
  "maNhanVien": "NV004",
  "hoTen": "Phạm Văn D",
  "ngaySinh": "1998-03-15",
  "gioiTinh": "Nam",
  "phongBanId": 1,
  "chucVuId": 2
}
```

**Update Employee**
```
PUT /api/employees/{id}
Authorization: Bearer <token>
Content-Type: application/json
```

**Delete Employee**
```
DELETE /api/employees/{id}
Authorization: Bearer <token>
```

**Add Fingerprint**
```
POST /api/employees/{employeeId}/fingerprints
Authorization: Bearer <token>
Content-Type: application/json

{
  "viTriNgonTay": "Phải_CaiTay",
  "duongDanAnh": "fingerprints/NV004_right_thumb.jpg"
}
```

## 🧪 Testing with Postman

### 1. Login
- Method: POST
- URL: `http://localhost:8080/api/auth/login`
- Body:
  ```json
  {
    "username": "admin",
    "password": "admin123"
  }
  ```
- Copy token từ response

### 2. Add Bearer Token to All Requests
- Authorization tab → Type: Bearer Token
- Token: `<paste_token_here>`

### 3. Test Endpoints
- GET /api/employees
- POST /api/employees
- PUT /api/employees/{id}
- DELETE /api/employees/{id}

## 🔐 Security

- **JWT Bearer Token**: 24 hours expiration
- **Password**: BCrypt hashing
- **CORS**: Enabled for all origins (customize in SecurityConfig)
- **Session**: Stateless (STATELESS creation policy)

### Default Credentials
- Username: `admin`
- Password: `admin123`

## 📁 Project Structure

```
backend/
├── src/main/java/com/kttk/
│   ├── KTTKApplication.java          # Main Spring Boot class
│   ├── entity/                       # JPA Entities (5 tables)
│   │   ├── QuanLy.java
│   │   ├── PhongBan.java
│   │   ├── ChucVu.java
│   │   ├── NhanVien.java
│   │   └── MauVanTay.java
│   ├── dto/                          # Data Transfer Objects
│   │   ├── LoginRequest.java
│   │   ├── LoginResponse.java
│   │   ├── NhanVienDTO.java
│   │   └── MauVanTayDTO.java
│   ├── repository/                   # JPA Repositories
│   │   ├── QuanLyRepository.java
│   │   ├── PhongBanRepository.java
│   │   ├── ChucVuRepository.java
│   │   ├── NhanVienRepository.java
│   │   └── MauVanTayRepository.java
│   ├── service/                      # Business Logic
│   │   ├── AuthService.java
│   │   └── EmployeeService.java
│   ├── controller/                   # REST Controllers
│   │   ├── AuthController.java
│   │   └── EmployeeController.java
│   ├── config/                       # Configuration
│   │   ├── SecurityConfig.java
│   │   └── CustomUserDetailsService.java
│   └── security/                     # JWT Security
│       ├── JwtUtil.java
│       └── JwtAuthenticationFilter.java
├── src/main/resources/
│   └── application.properties        # Spring Boot config
├── pom.xml                           # Maven dependencies
├── database_schema.sql               # SQL Server schema
└── README.md                         # This file
```

## 🔧 Troubleshooting

### 1. Database Connection Error
```
Error: "Cannot get a connection, pool error"
```
**Solution**:
- Verify SQL Server is running: `sqlcmd -S localhost -U sa`
- Check connection string in `application.properties`
- Verify credentials (default: sa / YourPassword123)

### 2. JWT Secret Too Short
```
Error: "The signing key's size is 256 bits which is not secure enough"
```
**Solution**: Increase the secret in `application.properties` (already done, 256+ bits)

### 3.401 Unauthorized
```
Error: Invalid or expired token
```
**Solution**:
- Re-login to get fresh token
- Check Bearer token format: `Authorization: Bearer <token>`
- Verify token is not expired (24 hours lifetime)

### 4. CORS Error
```
Error: "No 'Access-Control-Allow-Origin' header"
```
**Solution**: Already enabled in SecurityConfig.java

## 📝 Next Steps

1. **Integration Testing**: Test with Frontend Java Swing app
2. **Load Testing**: Use Apache JMeter for performance testing
3. **Deployment**: Package as Docker container or deploy to cloud (Azure/AWS)
4. **Monitoring**: Add logging and monitoring with ELK stack

## 👥 Author
KTTK Project Team - Fingerprint Security System

## 📄 License
Proprietary - Internal Use Only
