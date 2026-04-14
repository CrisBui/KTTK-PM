package com.kttk;

import com.kttk.ui.LoginFrm;

/**
 * App - Điểm vào của ứng dụng Swing
 * Chạy LoginFrm là form đầu tiên
 */
public class App {
    public static void main(String[] args) {
        System.out.println("=== Hệ thống Kiểm tra An ninh Bằng Vân tay ===");
        System.out.println("Frontend - Java Swing Application");
        System.out.println("=====================================\n");
        
        // Khởi chạy LoginFrm là form đầu tiên
        LoginFrm.main(args);
    }
}
