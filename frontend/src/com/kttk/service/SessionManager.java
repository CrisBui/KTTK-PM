package com.kttk.service;

/**
 * SessionManager - Singleton Pattern
 * Quản lý JWT Token và thông tin người dùng đăng nhập
 * Dùng chung cho toàn app
 */
public class SessionManager {
    
    // Biến static duy nhất giữ instance
    private static SessionManager instance;
    
    // Biến lưu giữ JWT Token
    private String jwtToken;
    
    // Biến lưu giữ thông tin người dùng hiện tại
    private String username;
    private String role;
    
    /**
     * Constructor private để ngăn khởi tạo bên ngoài
     */
    private SessionManager() {
        this.jwtToken = null;
        this.username = null;
        this.role = null;
    }
    
    /**
     * Phương thức lấy instance duy nhất (Thread-safe)
     */
    public static synchronized SessionManager getInstance() {
        if (instance == null) {
            instance = new SessionManager();
        }
        return instance;
    }
    
    /**
     * Đặt JWT Token sau khi đăng nhập thành công
     * @param token - JWT Token lấy từ server
     */
    public void setJwtToken(String token) {
        this.jwtToken = token;
    }
    
    /**
     * Lấy JWT Token hiện tại
     * @return JWT Token hoặc null nếu chưa đăng nhập
     */
    public String getJwtToken() {
        return this.jwtToken;
    }
    
    /**
     * Đặt thông tin username
     */
    public void setUsername(String username) {
        this.username = username;
    }
    
    /**
     * Lấy username hiện tại
     */
    public String getUsername() {
        return this.username;
    }
    
    /**
     * Đặt role (ví dụ: ADMIN, USER, etc)
     */
    public void setRole(String role) {
        this.role = role;
    }
    
    /**
     * Lấy role hiện tại
     */
    public String getRole() {
        return this.role;
    }
    
    /**
     * Kiểm tra xem đã đăng nhập hay chưa
     * @return true nếu có JWT Token, false nếu chưa
     */
    public boolean isLoggedIn() {
        return this.jwtToken != null && !this.jwtToken.isEmpty();
    }
    
    /**
     * Đăng xuất - xóa toàn bộ thông tin
     */
    public void logout() {
        this.jwtToken = null;
        this.username = null;
        this.role = null;
    }
    
    /**
     * Lấy Authorization Header string cho HTTP Request
     * Format: "Bearer <token>"
     * @return Header value hoặc null nếu chưa đăng nhập
     */
    public String getAuthorizationHeader() {
        if (this.jwtToken != null) {
            return "Bearer " + this.jwtToken;
        }
        return null;
    }
}
