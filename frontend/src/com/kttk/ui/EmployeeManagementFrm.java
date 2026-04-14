package com.kttk.ui;

import com.kttk.dao.EmployeeDAO;
import com.kttk.device.DeviceHelper;
import com.kttk.device.FingerprintListener;
import com.kttk.model.MauVanTay;
import com.kttk.model.NhanVien;
import com.kttk.service.SessionManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * EmployeeManagementFrm - Form quản lý nhân viên
 * Ứng dụng toàn bộ classes từ Nhiệm vụ 2:
 * - SessionManager (JWT Token)
 * - EmployeeDAO (API calls)
 * - DeviceHelper (Fingerprint Device)
 * - FingerprintListener (Observer Pattern)
 */
public class EmployeeManagementFrm extends JFrame implements FingerprintListener {
    
    // UI Components
    private JLabel lblWelcome;
    private JTable tableEmployees;
    private JButton btnRefresh;
    private JButton btnAdd;
    private JButton btnCapture;
    private JButton btnLogout;
    private JLabel lblFingerprintStatus;
    private JTextArea txtLog;
    
    // DAOs
    private EmployeeDAO employeeDAO;
    private DeviceHelper deviceHelper;
    
    // Data
    private List<NhanVien> employeesList;
    private DefaultTableModel tableModel;
    
    public EmployeeManagementFrm() {
        initComponents();
        this.employeeDAO = new EmployeeDAO();
        this.deviceHelper = DeviceHelper.getInstance();
        
        // Đăng ký form này là listener của DeviceHelper
        this.deviceHelper.addListener(this);
        
        // Load danh sách nhân viên lần đầu
        loadEmployees();
    }
    
    /**
     * Khởi tạo UI
     */
    private void initComponents() {
        setTitle("Hệ thống Kiểm tra An ninh - Quản lý Nhân viên");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        
        // Panel chính
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // ===== TOP PANEL: Welcome & Buttons =====
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        
        lblWelcome = new JLabel("Chào: " + SessionManager.getInstance().getUsername());
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 14));
        topPanel.add(lblWelcome);
        
        topPanel.add(Box.createHorizontalGlue());
        
        btnRefresh = new JButton("Tải lại");
        btnRefresh.addActionListener(e -> loadEmployees());
        topPanel.add(btnRefresh);
        
        btnAdd = new JButton("Thêm nhân viên");
        btnAdd.addActionListener(e -> showAddEmployeeDialog());
        topPanel.add(btnAdd);
        
        btnCapture = new JButton("Quét vân tay (Test)");
        btnCapture.addActionListener(e -> startFingerprintCapture());
        topPanel.add(btnCapture);
        
        btnLogout = new JButton("Đăng xuất");
        btnLogout.addActionListener(e -> handleLogout());
        topPanel.add(btnLogout);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        
        // ===== CENTER: Employee Table =====
        String[] columnNames = {"ID", "Mã NV", "Họ tên", "Phòng ban", "Chức vụ"};
        tableModel = new DefaultTableModel(columnNames, 0);
        tableEmployees = new JTable(tableModel);
        tableEmployees.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(tableEmployees);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        // ===== BOTTOM PANEL: Fingerprint Status & Log =====
        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        
        // Fingerprint status
        lblFingerprintStatus = new JLabel("Trạng thái vân tay: Sẵn sàng");
        lblFingerprintStatus.setFont(new Font("Arial", Font.PLAIN, 11));
        lblFingerprintStatus.setForeground(Color.BLUE);
        bottomPanel.add(lblFingerprintStatus, BorderLayout.NORTH);
        
        // Log text area
        txtLog = new JTextArea(4, 80);
        txtLog.setEditable(false);
        txtLog.setFont(new Font("Courier", Font.PLAIN, 10));
        JScrollPane logScrollPane = new JScrollPane(txtLog);
        bottomPanel.add(logScrollPane, BorderLayout.CENTER);
        
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    /**
     * Load danh sách nhân viên từ API
     */
    private void loadEmployees() {
        new Thread(() -> {
            addLog("[*] Đang tải danh sách nhân viên...");
            
            this.employeesList = employeeDAO.getAllEmployees();
            
            if (employeesList != null) {
                SwingUtilities.invokeLater(() -> {
                    // Xóa dữ liệu cũ
                    tableModel.setRowCount(0);
                    
                    // Thêm dữ liệu mới
                    for (NhanVien nv : employeesList) {
                        Object[] row = {
                            nv.getId(),
                            nv.getMaNhanVien(),
                            nv.getHoTen(),
                            nv.getTenPhongBan(),
                            nv.getTenChucVu()
                        };
                        tableModel.addRow(row);
                    }
                    
                    addLog("[OK] Tải danh sách thành công. Tổng: " + employeesList.size());
                });
            } else {
                SwingUtilities.invokeLater(() -> {
                    addLog("[ERROR] Lỗi khi tải danh sách!");
                    JOptionPane.showMessageDialog(EmployeeManagementFrm.this,
                            "Không thể tải danh sách nhân viên. Kiểm tra kết nối!",
                            "Lỗi",
                            JOptionPane.ERROR_MESSAGE);
                });
            }
        }).start();
    }
    
    /**
     * Hiện dialog thêm nhân viên
     */
    private void showAddEmployeeDialog() {
        JDialog dialog = new JDialog(this, "Thêm nhân viên mới", true);
        dialog.setSize(400, 400);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridLayout(7, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Form fields
        JLabel lbl1 = new JLabel("Mã nhân viên:");
        JTextField txtMaNV = new JTextField();
        panel.add(lbl1);
        panel.add(txtMaNV);
        
        JLabel lbl2 = new JLabel("Họ tên:");
        JTextField txtHoTen = new JTextField();
        panel.add(lbl2);
        panel.add(txtHoTen);
        
        JLabel lbl3 = new JLabel("Ngày sinh (YYYY-MM-DD):");
        JTextField txtNgaySinh = new JTextField();
        panel.add(lbl3);
        panel.add(txtNgaySinh);
        
        JLabel lbl4 = new JLabel("Giới tính:");
        JComboBox<String> cboGioiTinh = new JComboBox<>(new String[]{"NAM", "NỮ"});
        panel.add(lbl4);
        panel.add(cboGioiTinh);
        
        JLabel lbl5 = new JLabel("Phòng ban ID:");
        JTextField txtPhongBanId = new JTextField();
        panel.add(lbl5);
        panel.add(txtPhongBanId);
        
        JLabel lbl6 = new JLabel("Chức vụ ID:");
        JTextField txtChucVuId = new JTextField();
        panel.add(lbl6);
        panel.add(txtChucVuId);
        
        JButton btnSave = new JButton("Lưu");
        JButton btnCancel = new JButton("Hủy");
        panel.add(btnSave);
        panel.add(btnCancel);
        
        // Events
        btnSave.addActionListener(e -> {
            try {
                NhanVien nv = new NhanVien(
                    txtMaNV.getText(),
                    txtHoTen.getText(),
                    LocalDate.parse(txtNgaySinh.getText()),
                    (String) cboGioiTinh.getSelectedItem(),
                    Long.parseLong(txtPhongBanId.getText()),
                    Long.parseLong(txtChucVuId.getText())
                );
                
                // Gọi API thêm mới
                new Thread(() -> {
                    NhanVien result = employeeDAO.createEmployee(nv);
                    SwingUtilities.invokeLater(() -> {
                        if (result != null) {
                            addLog("[OK] Thêm nhân viên thành công!");
                            loadEmployees();
                            dialog.dispose();
                        } else {
                            addLog("[ERROR] Thêm thất bại!");
                        }
                    });
                }).start();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Dữ liệu không hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        btnCancel.addActionListener(e -> dialog.dispose());
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    /**
     * Bắt đầu quét vân tay (Test DeviceHelper)
     */
    private void startFingerprintCapture() {
        addLog("[*] Yêu cầu quét vân tay...");
        lblFingerprintStatus.setText("Trạng thái: Đang quét...");
        lblFingerprintStatus.setForeground(new Color(255, 165, 0));
        
        // Gọi DeviceHelper (chạy trên Thread riêng, không đơ UI)
        deviceHelper.requestCapture();
    }
    
    /**
     * Observer Pattern Implementation: FingerprintListener
     */
    @Override
    public void onCaptureSuccess(String fingerprintImagePath) {
        SwingUtilities.invokeLater(() -> {
            lblFingerprintStatus.setText("Trạng thái: Quét thành công! (" + fingerprintImagePath + ")");
            lblFingerprintStatus.setForeground(new Color(0, 150, 0));
            addLog("[OK] Vân tay quét thành công: " + fingerprintImagePath);
        });
    }
    
    @Override
    public void onCaptureFailed(String errorMessage) {
        SwingUtilities.invokeLater(() -> {
            lblFingerprintStatus.setText("Trạng thái: Lỗi - " + errorMessage);
            lblFingerprintStatus.setForeground(Color.RED);
            addLog("[ERROR] Quét vân tay thất bại: " + errorMessage);
        });
    }
    
    @Override
    public void onCaptureWaiting() {
        SwingUtilities.invokeLater(() -> {
            addLog("[*] Chờ đưa ngón tay vào scanner...");
        });
    }
    
    /**
     * Thêm dòng log vào text area
     */
    private void addLog(String message) {
        SwingUtilities.invokeLater(() -> {
            txtLog.append(message + "\n");
            txtLog.setCaretPosition(txtLog.getDocument().getLength());
        });
    }
    
    /**
     * Xử lý đăng xuất
     */
    private void handleLogout() {
        int result = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn đăng xuất?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) {
            SessionManager.getInstance().logout();
            deviceHelper.removeListener(this);
            dispose();
            
            // Quay lại LoginFrm
            LoginFrm loginFrm = new LoginFrm();
            loginFrm.setVisible(true);
        }
    }
    
    /**
     * Main - Thường được gọi từ LoginFrm sau khi login thành công
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            EmployeeManagementFrm frm = new EmployeeManagementFrm();
            frm.setVisible(true);
        });
    }
}
