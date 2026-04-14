package com.kttk.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "MauVanTay")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MauVanTay {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "viTriNgonTay", nullable = false, length = 50)
    private String viTriNgonTay;
    
    @Column(name = "duongDanAnh", nullable = false, length = 500)
    private String duongDanAnh;
    
    @Column(name = "ngayThuThap", nullable = false)
    private LocalDateTime ngayThuThap;
    
    @ManyToOne
    @JoinColumn(name = "nhanVienId", nullable = false)
    private NhanVien nhanVien;
    
    @PrePersist
    protected void onCreate() {
        if (this.ngayThuThap == null) {
            this.ngayThuThap = LocalDateTime.now();
        }
    }
}
