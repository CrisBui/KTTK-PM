package com.kttk.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Table(name = "ChucVu")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChucVu {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "maChucVu", unique = true, nullable = false, length = 50)
    private String maChucVu;
    
    @Column(name = "tenChucVu", nullable = false, length = 150)
    private String tenChucVu;
    
    @Column(name = "moTa", length = 500)
    private String moTa;
    
    @OneToMany(mappedBy = "chucVu", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<NhanVien> nhanVienList;
}
