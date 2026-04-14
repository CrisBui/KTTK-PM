package com.kttk.service;

import com.kttk.dto.NhanVienDTO;
import com.kttk.dto.MauVanTayDTO;
import com.kttk.entity.NhanVien;
import com.kttk.entity.PhongBan;
import com.kttk.entity.ChucVu;
import com.kttk.entity.MauVanTay;
import com.kttk.repository.NhanVienRepository;
import com.kttk.repository.PhongBanRepository;
import com.kttk.repository.ChucVuRepository;
import com.kttk.repository.MauVanTayRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {
    
    @Autowired
    private NhanVienRepository nhanVienRepository;
    
    @Autowired
    private PhongBanRepository phongBanRepository;
    
    @Autowired
    private ChucVuRepository chucVuRepository;
    
    @Autowired
    private MauVanTayRepository mauVanTayRepository;
    
    public List<NhanVienDTO> getAllEmployees() {
        return nhanVienRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public NhanVienDTO getEmployeeById(Long id) {
        NhanVien nhanVien = nhanVienRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        return convertToDTO(nhanVien);
    }
    
    public NhanVienDTO createEmployee(NhanVienDTO dto) {
        PhongBan phongBan = phongBanRepository.findById(dto.getPhongBanId())
                .orElseThrow(() -> new RuntimeException("Department not found"));
        
        ChucVu chucVu = chucVuRepository.findById(dto.getChucVuId())
                .orElseThrow(() -> new RuntimeException("Position not found"));
        
        NhanVien nhanVien = new NhanVien();
        nhanVien.setMaNhanVien(dto.getMaNhanVien());
        nhanVien.setHoTen(dto.getHoTen());
        nhanVien.setNgaySinh(dto.getNgaySinh());
        nhanVien.setGioiTinh(dto.getGioiTinh());
        nhanVien.setPhongBan(phongBan);
        nhanVien.setChucVu(chucVu);
        
        NhanVien saved = nhanVienRepository.save(nhanVien);
        return convertToDTO(saved);
    }
    
    public NhanVienDTO updateEmployee(Long id, NhanVienDTO dto) {
        NhanVien nhanVien = nhanVienRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        
        nhanVien.setHoTen(dto.getHoTen());
        nhanVien.setNgaySinh(dto.getNgaySinh());
        nhanVien.setGioiTinh(dto.getGioiTinh());
        
        if (dto.getPhongBanId() != null) {
            PhongBan phongBan = phongBanRepository.findById(dto.getPhongBanId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            nhanVien.setPhongBan(phongBan);
        }
        
        if (dto.getChucVuId() != null) {
            ChucVu chucVu = chucVuRepository.findById(dto.getChucVuId())
                    .orElseThrow(() -> new RuntimeException("Position not found"));
            nhanVien.setChucVu(chucVu);
        }
        
        NhanVien updated = nhanVienRepository.save(nhanVien);
        return convertToDTO(updated);
    }
    
    public void deleteEmployee(Long id) {
        nhanVienRepository.deleteById(id);
    }
    
    public void addFingerprint(Long employeeId, MauVanTayDTO dto) {
        NhanVien nhanVien = nhanVienRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        
        MauVanTay mauVanTay = new MauVanTay();
        mauVanTay.setViTriNgonTay(dto.getViTriNgonTay());
        mauVanTay.setDuongDanAnh(dto.getDuongDanAnh());
        mauVanTay.setNhanVien(nhanVien);
        
        mauVanTayRepository.save(mauVanTay);
    }
    
    private NhanVienDTO convertToDTO(NhanVien nhanVien) {
        NhanVienDTO dto = new NhanVienDTO();
        dto.setId(nhanVien.getId());
        dto.setMaNhanVien(nhanVien.getMaNhanVien());
        dto.setHoTen(nhanVien.getHoTen());
        dto.setNgaySinh(nhanVien.getNgaySinh());
        dto.setGioiTinh(nhanVien.getGioiTinh());
        dto.setPhongBanId(nhanVien.getPhongBan().getId());
        dto.setTenPhongBan(nhanVien.getPhongBan().getTenPhongBan());
        dto.setChucVuId(nhanVien.getChucVu().getId());
        dto.setTenChucVu(nhanVien.getChucVu().getTenChucVu());
        
        if (nhanVien.getMauVanTayList() != null && !nhanVien.getMauVanTayList().isEmpty()) {
            dto.setMauVanTayList(nhanVien.getMauVanTayList().stream()
                    .map(this::convertMauVanTayToDTO)
                    .collect(Collectors.toList()));
        }
        
        return dto;
    }
    
    private MauVanTayDTO convertMauVanTayToDTO(MauVanTay mauVanTay) {
        return new MauVanTayDTO(
                mauVanTay.getId(),
                mauVanTay.getViTriNgonTay(),
                mauVanTay.getDuongDanAnh(),
                mauVanTay.getNgayThuThap(),
                mauVanTay.getNhanVien().getId()
        );
    }
}
