# PowerShell Build Script for KTTK-PM Frontend
# Usage: .\build.ps1

$ProjectPath = $PSScriptRoot
$FrontendPath = Join-Path $ProjectPath "frontend"
$SrcPath = Join-Path $FrontendPath "src"
$BuildPath = Join-Path $FrontendPath "build"
$LibPath = Join-Path $FrontendPath "lib"

Write-Host "`n===== KTTK-PM Frontend - Build Script =====" -ForegroundColor Cyan
Write-Host "Project: $ProjectPath`n" -ForegroundColor Yellow

# Create build directory if not exists
if (-not (Test-Path $BuildPath)) {
    New-Item -ItemType Directory -Path $BuildPath | Out-Null
    Write-Host "[✓] Created build directory" -ForegroundColor Green
}

# Compile
Write-Host "`n[→] Compiling Java files..." -ForegroundColor Yellow

javac -encoding UTF-8 `
    -d $BuildPath `
    -cp "$LibPath/*" `
    "$SrcPath/com/kttk/model/LoginRequest.java" `
    "$SrcPath/com/kttk/model/LoginResponse.java" `
    "$SrcPath/com/kttk/model/NhanVien.java" `
    "$SrcPath/com/kttk/model/MauVanTay.java" `
    "$SrcPath/com/kttk/service/SessionManager.java" `
    "$SrcPath/com/kttk/device/FingerprintListener.java" `
    "$SrcPath/com/kttk/device/DeviceHelper.java" `
    "$SrcPath/com/kttk/dao/EmployeeDAO.java" `
    "$SrcPath/com/kttk/ui/LoginFrm.java" `
    "$SrcPath/com/kttk/ui/EmployeeManagementFrm.java" `
    "$SrcPath/com/kttk/App.java"

if ($LASTEXITCODE -eq 0) {
    Write-Host "[✓] Compilation successful!" -ForegroundColor Green
    Write-Host "`nBuild output: $BuildPath`n" -ForegroundColor Green
} else {
    Write-Host "[✗] Compilation failed!" -ForegroundColor Red
    exit 1
}
