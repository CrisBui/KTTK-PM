# 🚀 NEXT STEPS - Nhiệm vụ 1: Backend (Spring Boot)

**Hiện tại**: ✅ Frontend Java Swing hoàn thành (Nhiệm vụ 2)
**Tiếp theo**: ⏳ Backend Spring Boot (Nhiệm vụ 1) - JWT + CRUD APIs

---

## 📋 Checklist Nhiệm vụ 1

### **Part A: Project Setup**
- [ ] Tạo Maven/Gradle project cho Spring Boot 3
- [ ] Add dependencies: Spring Boot, Spring Security, JPA, JWT library
- [ ] Configure SQL Server connection (Data Source, JPA Hibernate)
- [ ] Create application.properties or application.yml

### **Part B: Database & JPA Entities**
- [ ] Create SQL Server Database
- [ ] Define 5 Entities:
  - [ ] PhongBan (DepartmentEntity)
  - [ ] ChucVu (PositionEntity)
  - [ ] NhanVien (EmployeeEntity) - FK to PhongBan, ChucVu
  - [ ] MauVanTay (FingerprintEntity) - FK to NhanVien
  - [ ] QuanLy (Admin user)
- [ ] Create JPA Repositories

### **Part C: Security & JWT**
- [ ] Implement JWT Token Generator (HS256 or RS256)
- [ ] Configure Spring Security:
  - [ ] Allow `/api/auth/login` as PUBLIC
  - [ ] Protect `/api/employees/**` with JWT Bearer Token
  - [ ] Add JWT Filter to request processing chain
- [ ] Create JWT Utility Class

### **Part D: Controllers**
- [ ] AuthController:
  - [ ] `POST /api/auth/login` (username, password) → {token, username, role}
  - [ ] `POST /api/auth/logout` (optional)
- [ ] EmployeeController (CRUD):
  - [ ] `GET /api/employees/` - Get all employees
  - [ ] `GET /api/employees/{id}` - Get by ID
  - [ ] `POST /api/employees/` - Create (accept mauVanTayList in JSON)
  - [ ] `PUT /api/employees/{id}` - Update
  - [ ] `DELETE /api/employees/{id}` - Delete

### **Part E: Services & Business Logic**
- [ ] EmployeeService (handle CRUD logic)
- [ ] AuthService (generate JWT, validate credentials)
- [ ] Input validation & exception handling

### **Part F: Testing**
- [ ] Test `/api/auth/login` with Postman
- [ ] Test JWT Token validation
- [ ] Test all CRUD endpoints with Bearer Token
- [ ] Test integration with Frontend

---

## 🛠️ Quick Backend Setup

### **Step 1: Create Spring Boot Project**

**Option A: Spring Initializr (Web)**
1. Go to https://start.spring.io
2. Select:
   - Project: Maven
   - Language: Java
   - Spring Boot: 3.2.x (latest)
   - Packaging: JAR
   - Java: 11 or 17

3. Dependencies:
   - Spring Web
   - Spring Data JPA
   - Spring Security
   - SQL Server Driver
   - Lombok (optional, but recommended)

4. Download & Extract

**Option B: Maven CLI**
```bash
mvn archetype:generate \
  -DgroupId=com.kttk \
  -DartifactId=kttk-backend \
  -DarchetypeArtifactId=maven-archetype-quickstart
```

Then update pom.xml with Spring Boot dependencies.

---

### **Step 2: Add Dependencies (pom.xml)**

```xml
<dependencies>
    <!-- Spring Boot Web -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    
    <!-- Spring Boot Data JPA -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    
    <!-- Spring Security -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-security</artifactId>
    </dependency>
    
    <!-- SQL Server Driver -->
    <dependency>
        <groupId>com.microsoft.sqlserver</groupId>
        <artifactId>mssql-jdbc</artifactId>
        <version>12.4.0.jre11</version>
    </dependency>
    
    <!-- JWT (jjwt) -->
    <dependency>
        <groupId>io.jsonwebtoken</groupId>
        <artifactId>jjwt-api</artifactId>
        <version>0.12.3</version>
    </dependency>
    <dependency>
        <groupId>io.jsonwebtoken</groupId>
        <artifactId>jjwt-impl</artifactId>
        <version>0.12.3</version>
        <scope>runtime</scope>
    </dependency>
    <dependency>
        <groupId>io.jsonwebtoken</groupId>
        <artifactId>jjwt-jackson</artifactId>
        <version>0.12.3</version>
        <scope>runtime</scope>
    </dependency>
    
    <!-- Lombok (optional) -->
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <optional>true</optional>
    </dependency>
    
    <!-- Testing -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-test</artifactId>
        <scope>test</scope>
    </dependency>
</dependencies>
```

---

### **Step 3: Configure SQL Server (application.properties)**

```properties
# Server
server.port=8080

# **DATABASE - SQL Server**
spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=KTTK_PM;TrustServerCertificate=true
spring.datasource.username=sa
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.microsoft.sqlserver.jdbc.SQLServerDriver

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.SQLServer2012Dialect
spring.jpa.show-sql=false

# JWT Secret (Change in production!)
app.jwt.secret=MyVeryLongSecretKeyThatIsAtLeast256BitsForHS256AlgorithmJWTTokenGeneration2024
app.jwt.expiration=86400000

# Logging
logging.level.root=INFO
logging.level.org.springframework.web=DEBUG
```

---

### **Step 4: Create Database Schema**

```sql
-- Create database
CREATE DATABASE KTTK_PM;
USE KTTK_PM;

-- 1. PhongBan (Department)
CREATE TABLE PhongBan (
    id BIGINT PRIMARY KEY IDENTITY(1,1),
    maPhongBan NVARCHAR(50) UNIQUE NOT NULL,
    tenPhongBan NVARCHAR(255) NOT NULL
);

-- 2. ChucVu (Position)
CREATE TABLE ChucVu (
    id BIGINT PRIMARY KEY IDENTITY(1,1),
    maChucVu NVARCHAR(50) UNIQUE NOT NULL,
    tenChucVu NVARCHAR(255) NOT NULL
);

-- 3. NhanVien (Employee)
CREATE TABLE NhanVien (
    id BIGINT PRIMARY KEY IDENTITY(1,1),
    maNhanVien NVARCHAR(50) UNIQUE NOT NULL,
    hoTen NVARCHAR(255) NOT NULL,
    ngaySinh DATE,
    gioiTinh NVARCHAR(10),  -- 'NAM' or 'NỮ'
    phongBanId BIGINT FOREIGN KEY REFERENCES PhongBan(id),
    chucVuId BIGINT FOREIGN KEY REFERENCES ChucVu(id)
);

-- 4. MauVanTay (Fingerprint)
CREATE TABLE MauVanTay (
    id BIGINT PRIMARY KEY IDENTITY(1,1),
    viTriNgonTay NVARCHAR(50),  -- THUMB, INDEX, MIDDLE, RING, PINKY
    duongDanAnh NVARCHAR(500),
    ngayThuThap DATE,
    nhanVienId BIGINT FOREIGN KEY REFERENCES NhanVien(id) ON DELETE CASCADE
);

-- 5. QuanLy (Admin User)
CREATE TABLE QuanLy (
    id BIGINT PRIMARY KEY IDENTITY(1,1),
    username NVARCHAR(100) UNIQUE NOT NULL,
    password NVARCHAR(255) NOT NULL,  -- Hashed password
    role NVARCHAR(50)  -- 'ADMIN', 'USER', etc
);

-- Test data
INSERT INTO QuanLy (username, password, role) 
VALUES ('admin', 'hashed_password_here', 'ADMIN');
```

---

## 📝 JWT Token Generation Example

### **JwtUtil.java**

```java
@Component
@Slf4j
public class JwtUtil {
    
    @Value("${app.jwt.secret}")
    private String jwtSecret;
    
    @Value("${app.jwt.expiration}")
    private long jwtExpiration;
    
    /**
     * Generate JWT Token
     */
    public String generateToken(String username, String role) {
        return Jwts.builder()
                .setSubject(username)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(SignatureAlgorithm.HS256, jwtSecret)
                .compact();
    }
    
    /**
     * Extract username from token
     */
    public String extractUsername(String token) {
        return Jwts.parser()
                .setSigningKey(jwtSecret)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
    
    /**
     * Validate token
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            log.error("Invalid JWT token", e);
            return false;
        }
    }
}
```

---

## 🔐 Spring Security Configuration Example

### **SecurityConfig.java**

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            .authorizeRequests()
                .antMatchers("/api/auth/login").permitAll()  // Public API
                .antMatchers("/api/employees/**").authenticated()  // Protected
                .anyRequest().authenticated()
            .and()
            .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            .and()
            .addFilterBefore(jwtAuthFilter(), UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }
    
    @Bean
    public JwtAuthFilter jwtAuthFilter() {
        return new JwtAuthFilter();
    }
}
```

### **JwtAuthFilter.java**

```java
@Component
public class JwtAuthFilter extends OncePerRequestFilter {
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Override
    protected void doFilterInternal(HttpServletRequest request, 
            HttpServletResponse response, 
            FilterChain filterChain) throws ServletException, IOException {
        
        String authHeader = request.getHeader("Authorization");
        
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            
            if (jwtUtil.validateToken(token)) {
                String username = jwtUtil.extractUsername(token);
                
                // Set authentication in context
                UsernamePasswordAuthenticationToken auth = 
                    new UsernamePasswordAuthenticationToken(username, null, new ArrayList<>());
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }
        
        filterChain.doFilter(request, response);
    }
}
```

---

## 📚 API Endpoints Example

### **AuthController.java**

```java
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    @Autowired
    private AuthService authService;
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            LoginResponse response = authService.authenticate(
                request.getUsername(), 
                request.getPassword()
            );
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(401).body(
                new ErrorResponse("Invalid credentials", 401)
            );
        }
    }
}
```

### **EmployeeController.java**

```java
@RestController
@RequestMapping("/api/employees")
@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
public class EmployeeController {
    
    @Autowired
    private EmployeeService employeeService;
    
    @GetMapping("/")
    public ResponseEntity<List<NhanVienDTO>> getAllEmployees() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<NhanVienDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }
    
    @PostMapping("/")
    public ResponseEntity<NhanVienDTO> createEmployee(@RequestBody NhanVienDTO dto) {
        return ResponseEntity.status(201).body(employeeService.createEmployee(dto));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<NhanVienDTO> updateEmployee(
            @PathVariable Long id, 
            @RequestBody NhanVienDTO dto) {
        return ResponseEntity.ok(employeeService.updateEmployee(id, dto));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok("Deleted");
    }
}
```

---

## 🧪 Test with Postman

### **1. Login**
```
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
    "username": "admin",
    "password": "password123"
}

Response:
{
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "username": "admin",
    "role": "ADMIN"
}
```

### **2. Get Employees (with JWT)**
```
GET http://localhost:8080/api/employees/
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...

Response:
[
    {
        "id": 1,
        "maNhanVien": "NV001",
        "hoTen": "Nguyễn Văn A",
        "tenPhongBan": "Phòng IT",
        "tenChucVu": "Developer",
        "mauVanTayList": [...]
    },
    ...
]
```

---

## 📌 Integration Checklist

Once Backend is ready:

- [ ] Frontend can login successfully
- [ ] JWT Token is stored in SessionManager
- [ ] Frontend can fetch employees list
- [ ] Frontend can create new employee
- [ ] Frontend can update employee
- [ ] Frontend can delete employee
- [ ] Invalid JWT returns 401 → Auto logout
- [ ] Fingerprint capture still works (DeviceHelper)

---

## 🔗 Integration Points

**Backend → Frontend Communication**

```
Frontend.EmployeeDAO
    ↓ (POST /api/auth/login)
Backend.AuthController
    ↓ (validates + creates JWT)
Response: {token, username, role}
    ↓
Frontend.SessionManager.setJwtToken(token)
    ↓ (next request with Bearer token)
Frontend.EmployeeDAO.getAllEmployees()
    ↓ (GET with Authorization header)
Backend.EmployeeController
    ↓ (verify JWT + execute logic)
Response: List<NhanVien>
    ↓
Frontend.EmployeeManagementFrm
    ↓ (display in table)
```

---

## 💡 Pro Tips

1. **Use Spring Boot DevTools** for hot reload during development
2. **Add logging** to track JWT validation & API calls
3. **Use @Transactional** for complex multi-entity operations
4. **Validate input** with `@Valid` & Bean Validation
5. **Create DTOs** to separate Entity & API payload
6. **Use @ExceptionHandler** for centralized error handling
7. **Test each endpoint** before connecting to Frontend

---

**Ready to code Nhiệm vụ 1? Let's build the Backend! 🚀**
