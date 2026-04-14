package com.kttk.model;

import java.time.LocalDate;

/**
 * MauVanTay - DTO biểu diễn một mẫu vân tay
 */
public class MauVanTay {
    private Long id;
    private String viTriNgonTay;      // Vị trí ngón tay: "THUMB", "INDEX", "MIDDLE", "RING", "PINKY"
    private String duongDanAnh;       // Đường dẫn file ảnh vân tay
    private LocalDate ngayThuThap;    // Ngày thu thập mẫu vân tay
    private Long nhanVienId;          // ID nhân viên sở hữu vân tay này
    
    public MauVanTay() {}
    
    public MauVanTay(String viTriNgonTay, String duongDanAnh, LocalDate ngayThuThap, Long nhanVienId) {
        this.viTriNgonTay = viTriNgonTay;
        this.duongDanAnh = duongDanAnh;
        this.ngayThuThap = ngayThuThap;
        this.nhanVienId = nhanVienId;
    }
    
    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getViTriNgonTay() { return viTriNgonTay; }
    public void setViTriNgonTay(String viTriNgonTay) { this.viTriNgonTay = viTriNgonTay; }
    
    public String getDuongDanAnh() { return duongDanAnh; }
    public void setDuongDanAnh(String duongDanAnh) { this.duongDanAnh = duongDanAnh; }
    
    public LocalDate getNgayThuThap() { return ngayThuThap; }
    public void setNgayThuThap(LocalDate ngayThuThap) { this.ngayThuThap = ngayThuThap; }
    
    public Long getNhanVienId() { return nhanVienId; }
    public void setNhanVienId(Long nhanVienId) { this.nhanVienId = nhanVienId; }
    
    @Override
    public String toString() {
        return "MauVanTay{" +
                "id=" + id +
                ", viTriNgonTay='" + viTriNgonTay + '\'' +
                ", ngayThuThap=" + ngayThuThap +
                '}';
    }
}
