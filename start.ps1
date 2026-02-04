# Script khởi động dự án Demo Bất Động Sản

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "   Demo Bat Dong San - Maven Project" -ForegroundColor Yellow
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Kiểm tra JDK
Write-Host "Dang kiem tra JDK..." -ForegroundColor Green
$javaHome = $env:JAVA_HOME
if (-not $javaHome) {
    # Tìm JDK trong các vị trí thông thường
    $possiblePaths = @(
        "C:\Program Files\Java\jdk-17*",
        "C:\Program Files\Java\jdk-11*",
        "C:\Program Files\OpenJDK\jdk-17*",
        "C:\Program Files\Eclipse Adoptium\jdk-17*"
    )

    foreach ($pattern in $possiblePaths) {
        $found = Get-ChildItem -Path $pattern -Directory -ErrorAction SilentlyContinue | Select-Object -First 1
        if ($found) {
            $javaHome = $found.FullName
            break
        }
    }
}

if ($javaHome -and (Test-Path "$javaHome\bin\java.exe")) {
    Write-Host "  Tim thay JDK tai: $javaHome" -ForegroundColor Green
    $env:JAVA_HOME = $javaHome
    $env:PATH = "$javaHome\bin;$env:PATH"
} else {
    Write-Host "  KHONG TIM THAY JDK!" -ForegroundColor Red
    Write-Host ""
    Write-Host "  Vui long cai dat JDK 11 hoac cao hon:" -ForegroundColor Yellow
    Write-Host "  https://adoptium.net/" -ForegroundColor Cyan
    Write-Host ""
    pause
    exit 1
}

# Kiểm tra Maven
Write-Host ""
Write-Host "Dang kiem tra Maven..." -ForegroundColor Green
$mvnCmd = Get-Command mvn -ErrorAction SilentlyContinue

if (-not $mvnCmd) {
    Write-Host "  Maven khong co trong PATH" -ForegroundColor Yellow
    Write-Host ""
    Write-Host "========================================" -ForegroundColor Cyan
    Write-Host "   KHONG TIM THAY MAVEN!" -ForegroundColor Red
    Write-Host "========================================" -ForegroundColor Cyan
    Write-Host ""
    Write-Host "Giai phap de chay project:" -ForegroundColor Yellow
    Write-Host ""
    Write-Host "1. CAI MAVEN (10 phut):" -ForegroundColor Cyan
    Write-Host "   - Download: https://maven.apache.org/download.cgi" -ForegroundColor White
    Write-Host "   - Giai nen vao C:\apache-maven" -ForegroundColor White
    Write-Host "   - Them vao PATH" -ForegroundColor White
    Write-Host "   - Xem file: INSTALL_JAVA_MAVEN.md" -ForegroundColor White
    Write-Host ""
    Write-Host "2. DUNG INTELLIJ IDEA (DE NHAT - 5 phut):" -ForegroundColor Green
    Write-Host "   - Download: https://www.jetbrains.com/idea/download/" -ForegroundColor White
    Write-Host "   - Chon Community Edition (FREE)" -ForegroundColor White
    Write-Host "   - Open project -> Chon folder nay" -ForegroundColor White
    Write-Host "   - IntelliJ tu dong lo het!" -ForegroundColor White
    Write-Host "   - Xem file: INTELLIJ_GUIDE.md" -ForegroundColor White
    Write-Host ""
    Write-Host "3. DUNG NETBEANS (Neu da co):" -ForegroundColor Cyan
    Write-Host "   - Open project -> Chon folder nay" -ForegroundColor White
    Write-Host "   - NetBeans tu dong lo het!" -ForegroundColor White
    Write-Host "   - Xem file: NETBEANS_GUIDE.md" -ForegroundColor White
    Write-Host ""
    Write-Host "========================================" -ForegroundColor Cyan
    Write-Host "KHUYEN NGHI: Dung IntelliJ IDEA!" -ForegroundColor Green
    Write-Host "Nhanh nhat, de nhat, manh nhat!" -ForegroundColor Green
    Write-Host "========================================" -ForegroundColor Cyan
    Write-Host ""

    # Hỏi có muốn mở IntelliJ download page không
    $choice = Read-Host "Ban co muon mo trang download IntelliJ? (Y/N)"
    if ($choice -eq "Y" -or $choice -eq "y") {
        Start-Process "https://www.jetbrains.com/idea/download/"
    }

    Write-Host ""
    Write-Host "Nhan phim bat ky de thoat..." -ForegroundColor Gray
    pause
    exit 1
}

# Nếu có Maven, chạy project
Write-Host "  Tim thay Maven!" -ForegroundColor Green
Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "   DANG CHAY PROJECT..." -ForegroundColor Yellow
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Chạy Maven
Write-Host "Build va chay server..." -ForegroundColor Green
Write-Host "Doi khoang 1-2 phut..." -ForegroundColor Yellow
Write-Host ""

& mvn clean tomcat7:run

Write-Host ""
Write-Host "Server da dung!" -ForegroundColor Yellow
Write-Host "Nhan Ctrl+C de dung server" -ForegroundColor Gray
pause
