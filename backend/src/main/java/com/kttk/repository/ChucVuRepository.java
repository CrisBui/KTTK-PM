package com.kttk.repository;

import com.kttk.entity.ChucVu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ChucVuRepository extends JpaRepository<ChucVu, Long> {
    Optional<ChucVu> findByMaChucVu(String maChucVu);
}
