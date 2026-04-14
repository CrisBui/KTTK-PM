package com.kttk.repository;

import com.kttk.entity.MauVanTay;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MauVanTayRepository extends JpaRepository<MauVanTay, Long> {
    List<MauVanTay> findByNhanVienId(Long nhanVienId);
    List<MauVanTay> findByViTriNgonTayAndNhanVienId(String viTriNgonTay, Long nhanVienId);
}
