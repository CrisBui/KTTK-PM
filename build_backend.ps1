# PowerShell Build Script for KTTK Backend

Write-Host "=========================================="
Write-Host "  KTTK Backend Build Script (Maven)"
Write-Host "=========================================="
Write-Host ""

# Check if Maven is installed
Write-Host "Checking Maven installation..." -ForegroundColor Cyan
$mavenVersion = mvn -version 2>$null
if ($LASTEXITCODE -ne 0) {
    Write-Host "ERROR: Maven not found! Please install Maven first." -ForegroundColor Red
    Write-Host "Download from: https://maven.apache.org/download.cgi"
    exit 1
}
Write-Host $mavenVersion -ForegroundColor Green
Write-Host ""

# Navigate to backend folder
Write-Host "Building Backend..." -ForegroundColor Cyan
Set-Location -Path .\backend

# Clean and Build
Write-Host "Running: mvn clean package..." -ForegroundColor Yellow
mvn clean package -DskipTests

if ($LASTEXITCODE -eq 0) {
    Write-Host ""
    Write-Host "✓ Build Successful!" -ForegroundColor Green
    Write-Host "Output JAR: backend/target/kttk-backend-1.0.0.jar" -ForegroundColor Green
    Write-Host ""
    Write-Host "Next steps:" -ForegroundColor Cyan
    Write-Host "1. Setup SQL Server database using: backend/database_schema.sql" -ForegroundColor Yellow
    Write-Host "2. Run backend: mvn spring-boot:run" -ForegroundColor Yellow
    Write-Host "3. API will be available at: http://localhost:8080/api/" -ForegroundColor Yellow
} else {
    Write-Host ""
    Write-Host "✗ Build Failed!" -ForegroundColor Red
    Write-Host "Check error messages above" -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "=========================================="
