@echo off
echo ========================================
echo   Demo Bat Dong San - Maven Project
echo ========================================
echo.

:menu
echo Chon mot trong cac tuy chon sau:
echo.
echo [1] Build project (mvn clean install)
echo [2] Run project (mvn tomcat7:run)
echo [3] Build va Run (mvn clean tomcat7:run)
echo [4] Package WAR file (mvn clean package)
echo [5] Clean project (mvn clean)
echo [6] Test connection (java -version, mvn -version)
echo [7] Thoat
echo.

set /p choice="Nhap lua chon cua ban (1-7): "

if "%choice%"=="1" goto build
if "%choice%"=="2" goto run
if "%choice%"=="3" goto buildrun
if "%choice%"=="4" goto package
if "%choice%"=="5" goto clean
if "%choice%"=="6" goto test
if "%choice%"=="7" goto end

echo Lua chon khong hop le!
goto menu

:build
echo.
echo Dang build project...
call mvn clean install
echo.
pause
goto menu

:run
echo.
echo Dang chay server...
echo Server se chay tai: http://localhost:8080/batdongsan
echo Nhan Ctrl+C de dung server
echo.
call mvn tomcat7:run
pause
goto menu

:buildrun
echo.
echo Dang build va chay project...
echo Server se chay tai: http://localhost:8080/batdongsan
echo Nhan Ctrl+C de dung server
echo.
call mvn clean tomcat7:run
pause
goto menu

:package
echo.
echo Dang tao WAR file...
call mvn clean package
echo.
echo WAR file duoc tao tai: target\demo-batdongsan.war
echo.
pause
goto menu

:clean
echo.
echo Dang xoa cac file build...
call mvn clean
echo.
pause
goto menu

:test
echo.
echo Kiem tra Java version:
call java -version
echo.
echo Kiem tra Maven version:
call mvn -version
echo.
pause
goto menu

:end
echo.
echo Tam biet!
exit
