package com.kttk.repository;

import com.kttk.entity.NhanVien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface NhanVienRepository extends JpaRepository<NhanVien, Long> {
    Optional<NhanVien> findByMaNhanVien(String maNhanVien);
    List<NhanVien> findByPhongBanId(Long phongBanId);
    List<NhanVien> findByChucVuId(Long chucVuId);
}
