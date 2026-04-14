# PowerShell Run Script for KTTK Backend

Write-Host "=========================================="
Write-Host "  KTTK Backend Startup"
Write-Host "=========================================="
Write-Host ""

# Check if Maven is installed
Write-Host "Checking Maven installation..." -ForegroundColor Cyan
$mavenVersion = mvn -version 2>$null
if ($LASTEXITCODE -ne 0) {
    Write-Host "ERROR: Maven not found!" -ForegroundColor Red
    exit 1
}
Write-Host "✓ Maven is installed" -ForegroundColor Green
Write-Host ""

# Navigate to backend folder
Set-Location -Path .\backend

# Check database connectivity
Write-Host "Checking SQL Server connectivity..." -ForegroundColor Cyan
$sqlCheckResult = sqlcmd -S localhost -U sa -P YourPassword123 -Q "SELECT 1" 2>$null
if ($LASTEXITCODE -ne 0) {
    Write-Host "WARNING: Could not connect to SQL Server" -ForegroundColor Yellow
    Write-Host "Make sure SQL Server is running and database KTTK_PM exists"
    Write-Host "Run: sqlcmd -S localhost -U sa -P YourPassword123 -i ../backend/database_schema.sql"
    Write-Host ""
} else {
    Write-Host "✓ SQL Server connection successful" -ForegroundColor Green
    Write-Host ""
}

# Start Backend
Write-Host "Starting KTTK Backend on port 8080..." -ForegroundColor Cyan
Write-Host "Press Ctrl+C to stop the server" -ForegroundColor Yellow
Write-Host ""
Write-Host "=========================================="
Write-Host ""

mvn spring-boot:run

Write-Host ""
Write-Host "=========================================="
Write-Host "Backend stopped" -ForegroundColor Yellow
Write-Host "=========================================="
