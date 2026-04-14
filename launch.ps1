# PowerShell Run Script for KTTK-PM Frontend
# Usage: .\launch.ps1

$ProjectPath = $PSScriptRoot
$FrontendPath = Join-Path $ProjectPath "frontend"
$BuildPath = Join-Path $FrontendPath "build"
$LibPath = Join-Path $FrontendPath "lib"

Write-Host "`n===== KTTK-PM Frontend - Launch Script =====" -ForegroundColor Cyan

# Check if build directory exists
if (-not (Test-Path $BuildPath)) {
    Write-Host "[✗] Build directory not found!" -ForegroundColor Red
    Write-Host "`nPlease run: .\build.ps1" -ForegroundColor Yellow
    exit 1
}

Write-Host "[→] Starting application..." -ForegroundColor Yellow
Write-Host "`nClasspath: $BuildPath;$LibPath/*`n" -ForegroundColor Gray

# Launch
java -cp "$BuildPath;$LibPath/*" com.kttk.App

if ($LASTEXITCODE -ne 0) {
    Write-Host "`n[✗] Application exited with error code: $LASTEXITCODE" -ForegroundColor Red
}
