@echo off
REM Script untuk upload ke GitHub
echo.
echo ========================================
echo   Upload Perpustakaan ke GitHub
echo ========================================
echo.

cd /d "c:\xampp\htdocs\perpus"

REM Cek apakah Git sudah terinstall
git --version >nul 2>&1
if errorlevel 1 (
    echo [ERROR] Git belum terinstall!
    echo Silakan install Git terlebih dahulu dari: https://git-scm.com/download/win
    echo.
    pause
    exit /b 1
)

echo [1/6] Konfigurasi Git user...
git config --global user.name "MuhammadRayzaJamal"
git config --global user.email "rayzajamal@example.com"

echo [2/6] Inisialisasi repository...
git init

echo [3/6] Tambahkan semua file...
git add .

echo [4/6] Commit pertama...
git commit -m "Initial commit: Perpustakaan Desktop Application with Java Swing"

echo [5/6] Tambah remote repository...
git remote add origin https://github.com/MuhammadRayzaJamal/perpustakaan.git

echo [6/6] Push ke GitHub...
echo.
echo CATATAN: Anda akan diminta username dan password/token GitHub
echo Username: MuhammadRayzaJamal
echo Password: Gunakan Personal Access Token (bukan password biasa)
echo.
echo Cara buat token: https://github.com/settings/tokens
echo.
git push -u origin main

echo.
echo ========================================
echo   Upload Selesai!
echo ========================================
echo.
echo Silakan cek: https://github.com/MuhammadRayzaJamal/perpustakaan
echo.
pause
