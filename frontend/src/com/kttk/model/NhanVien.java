package com.kttk.model;

import java.time.LocalDate;
import java.util.List;

/**
 * NhanVien - DTO biểu diễn thông tin một nhân viên
 */
public class NhanVien {
    private Long id;
    private String maNhanVien;
    private String hoTen;
    private LocalDate ngaySinh;
    private String gioiTinh;  // "NAM" hoặc "NỮ"
    private Long phongBanId;
    private String tenPhongBan;  // Tên phòng ban để hiển thị
    private Long chucVuId;
    private String tenChucVu;    // Tên chức vụ để hiển thị
    private List<MauVanTay> mauVanTayList;  // Danh sách vân tay của NH
    
    public NhanVien() {}
    
    public NhanVien(String maNhanVien, String hoTen, LocalDate ngaySinh, String gioiTinh, 
                    Long phongBanId, Long chucVuId) {
        this.maNhanVien = maNhanVien;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.phongBanId = phongBanId;
        this.chucVuId = chucVuId;
    }
    
    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getMaNhanVien() { return maNhanVien; }
    public void setMaNhanVien(String maNhanVien) { this.maNhanVien = maNhanVien; }
    
    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    
    public LocalDate getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(LocalDate ngaySinh) { this.ngaySinh = ngaySinh; }
    
    public String getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(String gioiTinh) { this.gioiTinh = gioiTinh; }
    
    public Long getPhongBanId() { return phongBanId; }
    public void setPhongBanId(Long phongBanId) { this.phongBanId = phongBanId; }
    
    public String getTenPhongBan() { return tenPhongBan; }
    public void setTenPhongBan(String tenPhongBan) { this.tenPhongBan = tenPhongBan; }
    
    public Long getChucVuId() { return chucVuId; }
    public void setChucVuId(Long chucVuId) { this.chucVuId = chucVuId; }
    
    public String getTenChucVu() { return tenChucVu; }
    public void setTenChucVu(String tenChucVu) { this.tenChucVu = tenChucVu; }
    
    public List<MauVanTay> getMauVanTayList() { return mauVanTayList; }
    public void setMauVanTayList(List<MauVanTay> mauVanTayList) { this.mauVanTayList = mauVanTayList; }
    
    @Override
    public String toString() {
        return "NhanVien{" +
                "id=" + id +
                ", maNhanVien='" + maNhanVien + '\'' +
                ", hoTen='" + hoTen + '\'' +
                ", ngaySinh=" + ngaySinh +
                ", gioiTinh='" + gioiTinh + '\'' +
                ", tenPhongBan='" + tenPhongBan + '\'' +
                ", tenChucVu='" + tenChucVu + '\'' +
                '}';
    }
}
