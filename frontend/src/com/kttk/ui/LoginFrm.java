package com.kttk.ui;

import com.kttk.dao.EmployeeDAO;
import com.kttk.model.LoginResponse;
import com.kttk.service.SessionManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * LoginFrm - Form đăng nhập
 * GỌI API /api/auth/login để lấy JWT Token
 * Lưu token vào SessionManager (Singleton) để dùng chung toàn app
 */
public class LoginFrm extends JFrame {
    
    // UI Components
    private JLabel lblTitle;
    private JLabel lblUsername;
    private JLabel lblPassword;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnReset;
    private JLabel lblStatus;
    
    // Data Access Object
    private EmployeeDAO employeeDAO;
    
    public LoginFrm() {
        initComponents();
        this.employeeDAO = new EmployeeDAO();
    }
    
    /**
     * Khởi tạo các UI components
     */
    private void initComponents() {
        // Cấu hình JFrame
        setTitle("Hệ thống kiểm tra an ninh bằng vân tay - Đăng nhập");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);  // Hiển thị giữa màn hình
        setResizable(false);
        
        // Panel chính
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBackground(new Color(240, 240, 240));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // ===== TITLE =====
        lblTitle = new JLabel("ĐĂNG NHẬP");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(lblTitle, gbc);
        
        // ===== USERNAME =====
        lblUsername = new JLabel("Tên đăng nhập:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        mainPanel.add(lblUsername, gbc);
        
        txtUsername = new JTextField(15);
        gbc.gridx = 1;
        gbc.gridy = 1;
        mainPanel.add(txtUsername, gbc);
        
        // ===== PASSWORD =====
        lblPassword = new JLabel("Mật khẩu:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        mainPanel.add(lblPassword, gbc);
        
        txtPassword = new JPasswordField(15);
        gbc.gridx = 1;
        gbc.gridy = 2;
        mainPanel.add(txtPassword, gbc);
        
        // ===== BUTTONS =====
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 240, 240));
        
        btnLogin = new JButton("Đăng nhập");
        btnLogin.setFont(new Font("Arial", Font.PLAIN, 12));
        btnLogin.setPreferredSize(new Dimension(100, 35));
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });
        buttonPanel.add(btnLogin);
        
        btnReset = new JButton("Reset");
        btnReset.setFont(new Font("Arial", Font.PLAIN, 12));
        btnReset.setPreferredSize(new Dimension(100, 35));
        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleReset();
            }
        });
        buttonPanel.add(btnReset);
        
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(buttonPanel, gbc);
        
        // ===== STATUS LABEL =====
        lblStatus = new JLabel("Sẵn sàng");
        lblStatus.setFont(new Font("Arial", Font.ITALIC, 11));
        lblStatus.setForeground(Color.GRAY);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        mainPanel.add(lblStatus, gbc);
        
        // Thêm panel chính vào JFrame
        add(mainPanel);
    }
    
    /**
     * Xử lý sự kiện đăng nhập
     */
    private void handleLogin() {
        // Lấy dữ liệu từ form
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        
        // Kiểm tra validation
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                    "Vui lòng nhập đủ tên đăng nhập và mật khẩu!", 
                    "Lỗi", 
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Hiển thị trạng thái đang xử lý
        lblStatus.setText("Đang đăng nhập...");
        lblStatus.setForeground(new Color(0, 100, 200));
        btnLogin.setEnabled(false);
        
        // Gọi API login trên Thread riêng (tránh đơ UI)
        new Thread(() -> {
            try {
                // Gọi API login qua EmployeeDAO
                LoginResponse response = employeeDAO.login(username, password);
                
                if (response != null && response.getToken() != null) {
                    // Đăng nhập thành công!
                    // Lưu JWT Token vào SessionManager
                    SessionManager sessionManager = SessionManager.getInstance();
                    sessionManager.setJwtToken(response.getToken());
                    sessionManager.setUsername(response.getUsername());
                    sessionManager.setRole(response.getRole());
                    
                    // Cập nhật UI trên main thread
                    SwingUtilities.invokeLater(() -> {
                        lblStatus.setText("Đăng nhập thành công!");
                        lblStatus.setForeground(new Color(0, 150, 0));
                        
                        JOptionPane.showMessageDialog(LoginFrm.this,
                                "Chào mừng " + response.getUsername() + "!\n" +
                                "Đăng nhập thành công.",
                                "Thành công",
                                JOptionPane.INFORMATION_MESSAGE);
                        
                        // Sau 1 giây, đóng form (trong thực tế có thể mở form khác)
                        Timer timer = new Timer(1000, e -> {
                            dispose();  // Đóng form đăng nhập
                            // Ở đây có thể gọi form chính của app
                        });
                        timer.setRepeats(false);
                        timer.start();
                    });
                    
                } else {
                    // Đăng nhập thất bại
                    SwingUtilities.invokeLater(() -> {
                        lblStatus.setText("Đăng nhập thất bại!");
                        lblStatus.setForeground(Color.RED);
                        btnLogin.setEnabled(true);
                        
                        JOptionPane.showMessageDialog(LoginFrm.this,
                                "Tên đăng nhập hoặc mật khẩu không đúng!",
                                "Lỗi đăng nhập",
                                JOptionPane.ERROR_MESSAGE);
                    });
                }
                
            } catch (Exception e) {
                System.err.println("Lỗi: " + e.getMessage());
                e.printStackTrace();
                
                SwingUtilities.invokeLater(() -> {
                    lblStatus.setText("Lỗi kết nối!");
                    lblStatus.setForeground(Color.RED);
                    btnLogin.setEnabled(true);
                    
                    JOptionPane.showMessageDialog(LoginFrm.this,
                            "Lỗi kết nối tới server: " + e.getMessage(),
                            "Lỗi",
                            JOptionPane.ERROR_MESSAGE);
                });
            }
        }).start();
    }
    
    /**
     * Xử lý sự kiện Reset - xóa dữ liệu trong form
     */
    private void handleReset() {
        txtUsername.setText("");
        txtPassword.setText("");
        txtUsername.requestFocus();
        lblStatus.setText("Sẵn sàng");
        lblStatus.setForeground(Color.GRAY);
    }
    
    /**
     * Main - Chạy ứng dụng
     */
    public static void main(String[] args) {
        // Chạy trên Event Dispatch Thread của Swing
        SwingUtilities.invokeLater(() -> {
            LoginFrm loginFrm = new LoginFrm();
            loginFrm.setVisible(true);
        });
    }
}
