package com.kttk.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "NhanVien")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NhanVien {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "maNhanVien", unique = true, nullable = false, length = 50)
    private String maNhanVien;
    
    @Column(name = "hoTen", nullable = false, length = 150)
    private String hoTen;
    
    @Column(name = "ngaySinh")
    private LocalDate ngaySinh;
    
    @Column(name = "gioiTinh", length = 10)
    private String gioiTinh;
    
    @ManyToOne
    @JoinColumn(name = "phongBanId", nullable = false)
    private PhongBan phongBan;
    
    @ManyToOne
    @JoinColumn(name = "chucVuId", nullable = false)
    private ChucVu chucVu;
    
    @OneToMany(mappedBy = "nhanVien", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MauVanTay> mauVanTayList;
}
