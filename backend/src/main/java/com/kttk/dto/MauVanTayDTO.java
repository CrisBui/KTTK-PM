package com.kttk.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MauVanTayDTO {
    private Long id;
    private String viTriNgonTay;
    private String duongDanAnh;
    private LocalDateTime ngayThuThap;
    private Long nhanVienId;
}
