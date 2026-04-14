@echo off
REM Script chạy Frontend Java Swing Application

setlocal enabledelayexpansion

set PROJECT_ROOT=%~dp0frontend
set BUILD_DIR=%PROJECT_ROOT%\build
set LIB_DIR=%PROJECT_ROOT%\lib

echo.
echo ===== HE THONG KIEM TRA AN NINH BANG VAN TAY =====
echo Run Script - Frontend Java Swing
echo.

REM Kiểm tra xem build directory có tồn tại không
if not exist "%BUILD_DIR%" (
    echo [ERROR] Build directory not found! Please run compile.bat first.
    pause
    exit /b 1
)

echo Running application...
echo.

REM Chạy ứng dụng (Classpath bao gồm build dir và toàn bộ lib)
java -cp "%BUILD_DIR%;%LIB_DIR%\*" com.kttk.App

pause
