-- ========== DATABASE CREATION ==========
-- Run this script in SQL Server Management Studio
-- Create database KTTK_PM

USE master;
GO

IF EXISTS (SELECT 1 FROM sys.databases WHERE name = 'KTTK_PM')
BEGIN
    DROP DATABASE KTTK_PM;
END
GO

CREATE DATABASE KTTK_PM;
GO

USE KTTK_PM;
GO

-- ========== TABLE CREATION ==========

-- QuanLy (Admin Users)
CREATE TABLE QuanLy (
    id BIGINT PRIMARY KEY IDENTITY(1,1),
    username NVARCHAR(50) NOT NULL UNIQUE,
    password NVARCHAR(255) NOT NULL,
    role NVARCHAR(50) NOT NULL DEFAULT 'ROLE_ADMIN',
    createdDate DATETIME NOT NULL DEFAULT GETDATE()
);

-- PhongBan (Department)
CREATE TABLE PhongBan (
    id BIGINT PRIMARY KEY IDENTITY(1,1),
    maPhongBan NVARCHAR(50) NOT NULL UNIQUE,
    tenPhongBan NVARCHAR(150) NOT NULL,
    moTa NVARCHAR(500)
);

-- ChucVu (Position)
CREATE TABLE ChucVu (
    id BIGINT PRIMARY KEY IDENTITY(1,1),
    maChucVu NVARCHAR(50) NOT NULL UNIQUE,
    tenChucVu NVARCHAR(150) NOT NULL,
    moTa NVARCHAR(500)
);

-- NhanVien (Employee)
CREATE TABLE NhanVien (
    id BIGINT PRIMARY KEY IDENTITY(1,1),
    maNhanVien NVARCHAR(50) NOT NULL UNIQUE,
    hoTen NVARCHAR(150) NOT NULL,
    ngaySinh DATE,
    gioiTinh NVARCHAR(10),
    phongBanId BIGINT NOT NULL,
    chucVuId BIGINT NOT NULL,
    CONSTRAINT FK_NhanVien_PhongBan FOREIGN KEY (phongBanId) REFERENCES PhongBan(id),
    CONSTRAINT FK_NhanVien_ChucVu FOREIGN KEY (chucVuId) REFERENCES ChucVu(id)
);

-- MauVanTay (Fingerprint)
CREATE TABLE MauVanTay (
    id BIGINT PRIMARY KEY IDENTITY(1,1),
    viTriNgonTay NVARCHAR(50) NOT NULL,
    duongDanAnh NVARCHAR(500) NOT NULL,
    ngayThuThap DATETIME NOT NULL DEFAULT GETDATE(),
    nhanVienId BIGINT NOT NULL,
    CONSTRAINT FK_MauVanTay_NhanVien FOREIGN KEY (nhanVienId) REFERENCES NhanVien(id) ON DELETE CASCADE
);

-- ========== INITIAL DATA ==========

-- Insert admin user (password: admin123, hashed with BCrypt)
-- Use https://www.bcryptcalculator.com/ or Spring's BCryptPasswordEncoder
-- For demo: password "admin123" -> $2a$10$SlVZcvF7H1wA.vWFS342J.bJ2L5AxLJ8SzXJzD8NUfxQNrfKsD1Ui
INSERT INTO QuanLy (username, password, role)
VALUES ('admin', '$2a$10$SlVZcvF7H1wA.vWFS342J.bJ2L5AxLJ8SzXJzD8NUfxQNrfKsD1Ui', 'ROLE_ADMIN');

-- Insert sample departments
INSERT INTO PhongBan (maPhongBan, tenPhongBan, moTa)
VALUES 
    ('PB001', 'Phòng đăng ký', 'Phòng quản lý đăng ký cư dân'),
    ('PB002', 'Phòng bảo vệ', 'Phòng bảo vệ an ninh'),
    ('PB003', 'Phòng hành chính', 'Phòng hành chính chung');

-- Insert sample positions
INSERT INTO ChucVu (maChucVu, tenChucVu, moTa)
VALUES 
    ('CV001', 'Giám đốc', 'Vị trí quản lý cao'),
    ('CV002', 'Nhân viên', 'Vị trí nhân viên bình thường'),
    ('CV003', 'Bảo vệ', 'Vị trí bảo vệ');

-- Insert sample employees
INSERT INTO NhanVien (maNhanVien, hoTen, ngaySinh, gioiTinh, phongBanId, chucVuId)
VALUES 
    ('NV001', 'Nguyễn Văn A', '1990-01-15', 'Nam', 1, 2),
    ('NV002', 'Trần Thị B', '1995-05-20', 'Nữ', 2, 3),
    ('NV003', 'Lê Văn C', '1992-10-10', 'Nam', 3, 1);

-- Insert sample fingerprints
INSERT INTO MauVanTay (viTriNgonTay, duongDanAnh, nhanVienId)
VALUES 
    ('Trái_CaiTay', 'fingerprints/NV001_left_thumb.jpg', 1),
    ('Phải_CaiTay', 'fingerprints/NV001_right_thumb.jpg', 1),
    ('Trái_TrỏTay', 'fingerprints/NV002_left_index.jpg', 2);

-- ========== VERIFY DATA ==========
SELECT 'Admin User Count:' AS 'Verification', COUNT(*) FROM QuanLy;
SELECT 'Department Count:', COUNT(*) FROM PhongBan;
SELECT 'Position Count:', COUNT(*) FROM ChucVu;
SELECT 'Employee Count:', COUNT(*) FROM NhanVien;
SELECT 'Fingerprint Count:', COUNT(*) FROM MauVanTay;

GO
