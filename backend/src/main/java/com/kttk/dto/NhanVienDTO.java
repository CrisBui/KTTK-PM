package com.kttk.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NhanVienDTO {
    private Long id;
    private String maNhanVien;
    private String hoTen;
    private LocalDate ngaySinh;
    private String gioiTinh;
    private Long phongBanId;
    private String tenPhongBan;
    private Long chucVuId;
    private String tenChucVu;
    private List<MauVanTayDTO> mauVanTayList;
}
