package com.kttk.device;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * DeviceHelper - Singleton Pattern + Observer Pattern
 * Giả lập thiết bị vân tay, chạy trên Thread riêng để tránh đơ giao diện
 * Khi quét xong, gọi callback lên các Observer (UI Form) đang lắng nghe
 */
public class DeviceHelper {
    
    // Singleton instance
    private static DeviceHelper instance;
    
    // Danh sách các listener đang lắng nghe sự kiện vân tay
    private List<FingerprintListener> listeners;
    
    // Thread quét vân tay hiện tại (nếu có)
    private Thread captureThread;
    
    // Flag kiểm tra xem có đang quét không
    private volatile boolean isCapturing;
    
    /**
     * Constructor private - Singleton Pattern
     */
    private DeviceHelper() {
        this.listeners = new ArrayList<>();
        this.isCapturing = false;
        this.captureThread = null;
    }
    
    /**
     * Lấy instance duy nhất của DeviceHelper (Thread-safe)
     */
    public static synchronized DeviceHelper getInstance() {
        if (instance == null) {
            instance = new DeviceHelper();
        }
        return instance;
    }
    
    /**
     * Đăng ký một listener để lắng nghe sự kiện vân tay
     * @param listener - FingerprintListener cần đăng ký
     */
    public void addListener(FingerprintListener listener) {
        if (listener != null && !this.listeners.contains(listener)) {
            this.listeners.add(listener);
            System.out.println("[DeviceHelper] Listener được đăng ký: " + listener.getClass().getSimpleName());
        }
    }
    
    /**
     * Hủy đăng ký một listener
     * @param listener - FingerprintListener cần hủy
     */
    public void removeListener(FingerprintListener listener) {
        if (listener != null) {
            this.listeners.remove(listener);
            System.out.println("[DeviceHelper] Listener được hủy: " + listener.getClass().getSimpleName());
        }
    }
    
    /**
     * Xóa toàn bộ listeners
     */
    public void clearListeners() {
        this.listeners.clear();
    }
    
    /**
     * Yêu cầu quét vân tay - Chạy trên Thread riêng
     * Giả lập: chờ 2 giây rồi trả về thành công
     */
    public void requestCapture() {
        // Nếu đang quét rồi thì không request thêm
        if (this.isCapturing) {
            System.out.println("[DeviceHelper] Đang quét vân tay, vui lòng chờ...");
            return;
        }
        
        // Thông báo bắt đầu quét cho toàn bộ listeners
        notifyOnCaptureWaiting();
        
        // Tạo Thread quét vân tay
        this.captureThread = new Thread(() -> {
            this.isCapturing = true;
            try {
                System.out.println("[DeviceHelper] Bắt đầu quét vân tay...");
                
                // Giả lập: chờ 2 giây
                Thread.sleep(2000);
                
                // Tạo đường dẫn ảnh giả lập (mô phỏng)
                String mockImagePath = generateMockImagePath();
                
                // Thông báo thành công cho listeners
                notifyOnCaptureSuccess(mockImagePath);
                System.out.println("[DeviceHelper] Quét vân tay thành công: " + mockImagePath);
                
            } catch (InterruptedException e) {
                // Nếu thread bị hủy, thông báo lỗi
                notifyOnCaptureFailed("Quét vân tay bị gián đoạn: " + e.getMessage());
                System.out.println("[DeviceHelper] Quét vân tay bị hủy.");
                
            } finally {
                this.isCapturing = false;
            }
        });
        
        // Đặt thread với độ ưu tiên thấp
        this.captureThread.setPriority(Thread.MIN_PRIORITY);
        
        // Bắt đầu thread
        this.captureThread.start();
    }
    
    /**
     * Hủy bỏ quét vân tay hiện tại
     */
    public void cancelCapture() {
        if (this.captureThread != null && this.captureThread.isAlive()) {
            this.captureThread.interrupt();
            System.out.println("[DeviceHelper] Đã hủy yêu cầu quét vân tay.");
        }
    }
    
    /**
     * Kiểm tra xem có đang quét không
     */
    public boolean isCapturing() {
        return this.isCapturing;
    }
    
    /**
     * Thông báo thành công cho toàn bộ listeners
     */
    private void notifyOnCaptureSuccess(String imagePath) {
        for (FingerprintListener listener : this.listeners) {
            listener.onCaptureSuccess(imagePath);
        }
    }
    
    /**
     * Thông báo lỗi cho toàn bộ listeners
     */
    private void notifyOnCaptureFailed(String errorMessage) {
        for (FingerprintListener listener : this.listeners) {
            listener.onCaptureFailed(errorMessage);
        }
    }
    
    /**
     * Thông báo đang chờ quét cho toàn bộ listeners
     */
    private void notifyOnCaptureWaiting() {
        for (FingerprintListener listener : this.listeners) {
            listener.onCaptureWaiting();
        }
    }
    
    /**
     * Tạo đường dẫn ảnh mô phỏng
     * Format: "fingerprints/mock_<timestamp>.png"
     */
    private String generateMockImagePath() {
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));
        return "fingerprints/mock_" + timestamp + ".png";
    }
}
