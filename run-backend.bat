@echo off
cd /d "%~dp0backend\target"
echo ====================================
echo Starting KEVBOOK Library Backend...
echo ====================================
echo.
java -jar perpustakaan-1.0.0.jar
pause
