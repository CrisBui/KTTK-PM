@echo off
REM Script biên dịch Frontend Java Swing
REM Yêu cầu: JDK 11+ đã được cài đặt

setlocal enabledelayexpansion

REM Xác định thư mục gốc
set PROJECT_ROOT=%~dp0frontend
set SRC_DIR=%PROJECT_ROOT%\src
set BUILD_DIR=%PROJECT_ROOT%\build
set LIB_DIR=%PROJECT_ROOT%\lib

echo.
echo ===== HE THONG KIEM TRA AN NINH BANG VAN TAY =====
echo Build Script - Frontend Java Swing
echo.

REM Tạo thư mục build nếu chưa có
if not exist "%BUILD_DIR%" (
    mkdir "%BUILD_DIR%"
    echo Created build directory: %BUILD_DIR%
)

REM Biên dịch toàn bộ source code
echo.
echo Compiling source files...
REM Note: Biên dịch theo thứ tự phụ thuộc (Model trước, sau đó Service, Device, DAO, cuối cùng UI)
javac -encoding UTF-8 ^
    -d "%BUILD_DIR%" ^
    -cp "%LIB_DIR%\*" ^
    "%SRC_DIR%\com\kttk\model\LoginRequest.java" ^
    "%SRC_DIR%\com\kttk\model\LoginResponse.java" ^
    "%SRC_DIR%\com\kttk\model\NhanVien.java" ^
    "%SRC_DIR%\com\kttk\model\MauVanTay.java" ^
    "%SRC_DIR%\com\kttk\service\SessionManager.java" ^
    "%SRC_DIR%\com\kttk\device\FingerprintListener.java" ^
    "%SRC_DIR%\com\kttk\device\DeviceHelper.java" ^
    "%SRC_DIR%\com\kttk\dao\EmployeeDAO.java" ^
    "%SRC_DIR%\com\kttk\ui\LoginFrm.java" ^
    "%SRC_DIR%\com\kttk\ui\EmployeeManagementFrm.java" ^
    "%SRC_DIR%\com\kttk\App.java"

if %errorlevel% neq 0 (
    echo.
    echo [ERROR] Compilation failed!
    pause
    exit /b 1
)

echo [OK] Compilation successful!
echo.
echo Build output: %BUILD_DIR%
pause
