package com.kttk.repository;

import com.kttk.entity.QuanLy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface QuanLyRepository extends JpaRepository<QuanLy, Long> {
    Optional<QuanLy> findByUsername(String username);
}
