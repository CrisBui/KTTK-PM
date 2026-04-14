package com.kttk.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Table(name = "PhongBan")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PhongBan {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "maPhongBan", unique = true, nullable = false, length = 50)
    private String maPhongBan;
    
    @Column(name = "tenPhongBan", nullable = false, length = 150)
    private String tenPhongBan;
    
    @Column(name = "moTa", length = 500)
    private String moTa;
    
    @OneToMany(mappedBy = "phongBan", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<NhanVien> nhanVienList;
}
