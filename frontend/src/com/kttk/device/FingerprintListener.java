package com.kttk.device;

/**
 * FingerprintListener - Interface Observer Pattern
 * Các class thực thi interface này sẽ lắng nghe sự kiện từ thiết bị vân tay
 */
public interface FingerprintListener {
    
    /**
     * Gọi khi scanner vân tay thành công
     * @param fingerprintImagePath - Đường dẫn ảnh vân tay được quét thành công
     */
    void onCaptureSuccess(String fingerprintImagePath);
    
    /**
     * Gọi khi scanner vân tay thất bại
     * @param errorMessage - Thông báo lỗi
     */
    void onCaptureFailed(String errorMessage);
    
    /**
     * Gọi khi đang chờ quét vân tay (có thể dùng để hiển thị loading)
     */
    void onCaptureWaiting();
}
