package com.kttk.dao;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.kttk.model.LoginRequest;
import com.kttk.model.LoginResponse;
import com.kttk.model.NhanVien;
import com.kttk.model.MauVanTay;
import com.kttk.service.SessionManager;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

/**
 * EmployeeDAO - Data Access Object
 * Gọi API Backend bằng HttpClient
 * BẮT BUỘC phải dính kèm JWT Token ở Header Authorization: Bearer <token>
 */
public class EmployeeDAO {
    
    // API Base URL
    private static final String API_BASE_URL = "http://localhost:8080/api";
    
    // HttpClient dùng chung cho toàn app
    private static final HttpClient httpClient = HttpClient.newHttpClient();
    
    // Gson dùng để serialize/deserialize JSON
    private static final Gson gson = new Gson();
    
    /**
     * Đăng nhập - Lấy JWT Token từ API /api/auth/login
     * @param username - Tên đăng nhập
     * @param password - Mật khẩu
     * @return LoginResponse chứa JWT Token, hoặc null nếu thất bại
     */
    public LoginResponse login(String username, String password) {
        try {
            // Tạo LoginRequest object
            LoginRequest loginRequest = new LoginRequest(username, password);
            String jsonBody = gson.toJson(loginRequest);
            
            System.out.println("[EmployeeDAO] Gửi yêu cầu đăng nhập...");
            
            // Tạo HTTP Request
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_BASE_URL + "/auth/login"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();
            
            // Gửi request và nhận response
            HttpResponse<String> response = httpClient.send(request, 
                    HttpResponse.BodyHandlers.ofString());
            
            // Kiểm tra status code
            if (response.statusCode() == 200) {
                // Parse JSON response thành LoginResponse object
                LoginResponse loginResponse = gson.fromJson(response.body(), LoginResponse.class);
                System.out.println("[EmployeeDAO] Đăng nhập thành công!");
                return loginResponse;
            } else {
                System.out.println("[EmployeeDAO] Đăng nhập thất bại. Status: " + response.statusCode());
                System.out.println("[EmployeeDAO] Response: " + response.body());
                return null;
            }
            
        } catch (Exception e) {
            System.out.println("[EmployeeDAO] Lỗi khi đăng nhập: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Lấy danh sách toàn bộ nhân viên
     * API: GET /api/employees/
     * Yêu cầu: JWT Token hợp lệ
     * @return List<NhanVien> hoặc null nếu thất bại
     */
    public List<NhanVien> getAllEmployees() {
        try {
            // Kiểm tra xem có JWT Token không
            if (!SessionManager.getInstance().isLoggedIn()) {
                System.out.println("[EmployeeDAO] Chưa đăng nhập! Không thể lấy danh sách nhân viên.");
                return null;
            }
            
            System.out.println("[EmployeeDAO] Đang lấy danh sách nhân viên...");
            
            // Tạo HTTP Request với JWT Token ở Header
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_BASE_URL + "/employees/"))
                    .header("Authorization", SessionManager.getInstance().getAuthorizationHeader())
                    .header("Content-Type", "application/json")
                    .GET()
                    .build();
            
            // Gửi request
            HttpResponse<String> response = httpClient.send(request, 
                    HttpResponse.BodyHandlers.ofString());
            
            // Kiểm tra status code
            if (response.statusCode() == 200) {
                // Parse JSON response thành List<NhanVien>
                List<NhanVien> employees = gson.fromJson(response.body(), 
                        new TypeToken<List<NhanVien>>(){}.getType());
                System.out.println("[EmployeeDAO] Lấy danh sách thành công. Số nhân viên: " + employees.size());
                return employees;
            } else if (response.statusCode() == 401) {
                System.out.println("[EmployeeDAO] Token không hợp lệ hoặc hết hạn!");
                SessionManager.getInstance().logout();
                return null;
            } else {
                System.out.println("[EmployeeDAO] Lỗi khi lấy danh sách. Status: " + response.statusCode());
                return null;
            }
            
        } catch (Exception e) {
            System.out.println("[EmployeeDAO] Lỗi: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Lấy thông tin chi tiết một nhân viên
     * API: GET /api/employees/{id}
     * @param employeeId - ID nhân viên
     * @return NhanVien hoặc null nếu thất bại
     */
    public NhanVien getEmployeeById(Long employeeId) {
        try {
            if (!SessionManager.getInstance().isLoggedIn()) {
                System.out.println("[EmployeeDAO] Chưa đăng nhập!");
                return null;
            }
            
            System.out.println("[EmployeeDAO] Lấy thông tin nhân viên ID: " + employeeId);
            
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_BASE_URL + "/employees/" + employeeId))
                    .header("Authorization", SessionManager.getInstance().getAuthorizationHeader())
                    .header("Content-Type", "application/json")
                    .GET()
                    .build();
            
            HttpResponse<String> response = httpClient.send(request, 
                    HttpResponse.BodyHandlers.ofString());
            
            if (response.statusCode() == 200) {
                NhanVien employee = gson.fromJson(response.body(), NhanVien.class);
                System.out.println("[EmployeeDAO] Lấy thông tin thành công: " + employee.getHoTen());
                return employee;
            } else if (response.statusCode() == 401) {
                System.out.println("[EmployeeDAO] Token không hợp lệ!");
                return null;
            } else {
                System.out.println("[EmployeeDAO] Không tìm thấy nhân viên. Status: " + response.statusCode());
                return null;
            }
            
        } catch (Exception e) {
            System.out.println("[EmployeeDAO] Lỗi: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Thêm mới một nhân viên (kèm danh sách vân tay)
     * API: POST /api/employees/
     * @param nhanVien - Object NhanVien chứa các thông tin cần thiết
     *                   (maNhanVien, hoTen, ngaySinh, gioiTinh, phongBanId, chucVuId, mauVanTayList)
     * @return NhanVien vừa tạo hoặc null nếu thất bại
     */
    public NhanVien createEmployee(NhanVien nhanVien) {
        try {
            if (!SessionManager.getInstance().isLoggedIn()) {
                System.out.println("[EmployeeDAO] Chưa đăng nhập!");
                return null;
            }
            
            System.out.println("[EmployeeDAO] Thêm mới nhân viên: " + nhanVien.getHoTen());
            
            // Chuyển object NhanVien thành JSON
            String jsonBody = gson.toJson(nhanVien);
            
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_BASE_URL + "/employees/"))
                    .header("Authorization", SessionManager.getInstance().getAuthorizationHeader())
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();
            
            HttpResponse<String> response = httpClient.send(request, 
                    HttpResponse.BodyHandlers.ofString());
            
            if (response.statusCode() == 201 || response.statusCode() == 200) {
                NhanVien createdEmployee = gson.fromJson(response.body(), NhanVien.class);
                System.out.println("[EmployeeDAO] Thêm mới thành công! ID: " + createdEmployee.getId());
                return createdEmployee;
            } else if (response.statusCode() == 401) {
                System.out.println("[EmployeeDAO] Token không hợp lệ!");
                return null;
            } else {
                System.out.println("[EmployeeDAO] Lỗi khi thêm mới. Status: " + response.statusCode());
                System.out.println("[EmployeeDAO] Response: " + response.body());
                return null;
            }
            
        } catch (Exception e) {
            System.out.println("[EmployeeDAO] Lỗi: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Cập nhật thông tin nhân viên
     * API: PUT /api/employees/{id}
     * @param employeeId - ID nhân viên cần cập nhật
     * @param nhanVien - Object NhanVien chứa thông tin mới
     * @return NhanVien sau khi cập nhật hoặc null nếu thất bại
     */
    public NhanVien updateEmployee(Long employeeId, NhanVien nhanVien) {
        try {
            if (!SessionManager.getInstance().isLoggedIn()) {
                System.out.println("[EmployeeDAO] Chưa đăng nhập!");
                return null;
            }
            
            System.out.println("[EmployeeDAO] Cập nhật nhân viên ID: " + employeeId);
            
            String jsonBody = gson.toJson(nhanVien);
            
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_BASE_URL + "/employees/" + employeeId))
                    .header("Authorization", SessionManager.getInstance().getAuthorizationHeader())
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();
            
            HttpResponse<String> response = httpClient.send(request, 
                    HttpResponse.BodyHandlers.ofString());
            
            if (response.statusCode() == 200) {
                NhanVien updatedEmployee = gson.fromJson(response.body(), NhanVien.class);
                System.out.println("[EmployeeDAO] Cập nhật thành công!");
                return updatedEmployee;
            } else if (response.statusCode() == 401) {
                System.out.println("[EmployeeDAO] Token không hợp lệ!");
                return null;
            } else {
                System.out.println("[EmployeeDAO] Lỗi khi cập nhật. Status: " + response.statusCode());
                return null;
            }
            
        } catch (Exception e) {
            System.out.println("[EmployeeDAO] Lỗi: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Xóa một nhân viên
     * API: DELETE /api/employees/{id}
     * @param employeeId - ID nhân viên cần xóa
     * @return true nếu xóa thành công, false nếu thất bại
     */
    public boolean deleteEmployee(Long employeeId) {
        try {
            if (!SessionManager.getInstance().isLoggedIn()) {
                System.out.println("[EmployeeDAO] Chưa đăng nhập!");
                return false;
            }
            
            System.out.println("[EmployeeDAO] Xóa nhân viên ID: " + employeeId);
            
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_BASE_URL + "/employees/" + employeeId))
                    .header("Authorization", SessionManager.getInstance().getAuthorizationHeader())
                    .header("Content-Type", "application/json")
                    .DELETE()
                    .build();
            
            HttpResponse<String> response = httpClient.send(request, 
                    HttpResponse.BodyHandlers.ofString());
            
            if (response.statusCode() == 200 || response.statusCode() == 204) {
                System.out.println("[EmployeeDAO] Xóa thành công!");
                return true;
            } else if (response.statusCode() == 401) {
                System.out.println("[EmployeeDAO] Token không hợp lệ!");
                return false;
            } else {
                System.out.println("[EmployeeDAO] Lỗi khi xóa. Status: " + response.statusCode());
                return false;
            }
            
        } catch (Exception e) {
            System.out.println("[EmployeeDAO] Lỗi: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}
