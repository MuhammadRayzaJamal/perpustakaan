# Panduan Instalasi KEVBOOK Library System

## Prasyarat

### 1. Java Development Kit (JDK)
- **Minimal**: JDK 17
- **Recommended**: JDK 21 atau 25
- Download: https://adoptium.net/

Verifikasi instalasi:
```cmd
java -version
javac -version
```

### 2. Maven (Optional - untuk rebuild backend)
- Download: https://maven.apache.org/download.cgi
- Extract ke folder (misal: C:\apache-maven)
- Tambahkan ke PATH: `C:\apache-maven\bin`

Verifikasi:
```cmd
mvn -version
```

## Langkah Instalasi

### Step 1: Download Project

```cmd
# Clone atau download ZIP dari GitHub
git clone https://github.com/MuhammadRayzaJamal/perpustakaan.git
cd perpustakaan
```

Atau download ZIP dan extract ke folder pilihan Anda (misal: `c:\xampp\htdocs\perpus`)

### Step 2: Setup Backend

```cmd
cd backend\target
```

File `perpustakaan-1.0.0.jar` sudah tersedia, langsung bisa dijalankan.

**Jika ingin rebuild:**
```cmd
cd backend
mvn clean package -DskipTests
```

### Step 3: Setup Frontend

```cmd
cd frontend-java
```

**Download JSON Library (jika belum ada):**
```cmd
powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/json/json/20230227/json-20230227.jar' -OutFile 'json-20230227.jar'"
```

**Compile:**
```cmd
javac -cp ".;json-20230227.jar" MainFrameWithImages.java LoginFrame.java
```

### Step 4: Running the Application

**Terminal 1 - Start Backend:**
```cmd
cd c:\xampp\htdocs\perpus\backend\target
java -jar perpustakaan-1.0.0.jar
```

Tunggu sampai muncul:
```
===================================
User default berhasil dibuat!
Username: rayza
Password: 12345
===================================
Started KevbookLibraryApplication in X.XXX seconds
```

**Terminal 2 - Start Frontend:**
```cmd
cd c:\xampp\htdocs\perpus\frontend-java
java -cp ".;json-20230227.jar" LoginFrame
```

### Step 5: Login

Window login akan muncul:
- **Username**: `rayza`
- **Password**: `12345`

## Batch Scripts (Windows)

### run-backend.bat
```batch
@echo off
echo ====================================================
echo   KEVBOOK Library - Kompilasi Frontend Java
echo ====================================================
echo.

set JAVA_HOME=C:\Program Files\Java\jdk-25
set PATH=%JAVA_HOME%\bin;%PATH%

cd frontend-java

if not exist json-20230227.jar (
    echo Mengunduh JSON library...
    powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/json/json/20230227/json-20230227.jar' -OutFile 'json-20230227.jar'"
)

echo Kompilasi...
javac -cp ".;json-20230227.jar" MainFrameWithImages.java LoginFrame.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo Kompilasi berhasil!
    echo Menjalankan aplikasi...
    echo.
    java -cp ".;json-20230227.jar" LoginFrame
) else (
    echo.
    echo Kompilasi gagal!
    pause
)
```

### run-frontend.bat
Sudah tersedia di project root.

## Konfigurasi

### Backend Port (application.properties)
```properties
server.port=8080

# Database H2
spring.datasource.url=jdbc:h2:file:./data/perpustakaan
spring.datasource.driverClassName=org.h2.Driver
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
```

### Frontend API URL (MainFrameWithImages.java)
```java
private static final String API_URL = "http://localhost:8080/api";
```

## Troubleshooting Installation

### Java tidak ditemukan
```cmd
# Windows - Set JAVA_HOME
setx JAVA_HOME "C:\Program Files\Java\jdk-25"
setx PATH "%PATH%;%JAVA_HOME%\bin"

# Restart Command Prompt
```

### Port 8080 sudah digunakan
```cmd
# Cek process yang menggunakan port 8080
netstat -ano | findstr :8080

# Kill process (ganti PID dengan angka dari command di atas)
taskkill /PID <PID> /F
```

### Class not found error
```cmd
# Pastikan compile dengan classpath yang benar
cd frontend-java
javac -cp ".;json-20230227.jar" *.java
```

### Database error saat start
```cmd
# Hapus database lama
del backend\target\*.mv.db

# Restart backend
cd backend\target
java -jar perpustakaan-1.0.0.jar
```

## Verifikasi Instalasi

### Test Backend
```cmd
# Cek health
curl http://localhost:8080/api/books

# Atau buka di browser
http://localhost:8080/api/books
```

Harus return JSON dengan list buku.

### Test Frontend
Setelah login, Anda harus melihat:
- ✅ Dashboard dengan 3 tabs (Daftar Buku, Anggota, Peminjaman)
- ✅ Tombol "+ TAMBAH BUKU BARU" (hijau)
- ✅ Card grid dengan 15 buku (5 kolom)
- ✅ Gambar cover buku loading

## Deployment Notes

### Development Mode
- Backend: H2 in-memory database (data hilang saat restart)
- Frontend: Run dari source code

### Production Mode (Future)
- Ganti H2 dengan MySQL/PostgreSQL
- Package frontend sebagai executable JAR
- Setup systemd service (Linux) atau Windows Service

## System Requirements

### Minimum
- OS: Windows 10/11, Linux, macOS
- RAM: 2 GB
- Storage: 100 MB
- Java: JDK 17+

### Recommended
- OS: Windows 11
- RAM: 4 GB+
- Storage: 500 MB
- Java: JDK 21 atau 25
- Screen: 1366x768 atau lebih besar

## Support

Jika ada masalah saat instalasi:
1. Cek Java version: `java -version`
2. Cek backend logs di terminal
3. Cek frontend console output
4. Buka issue di: https://github.com/MuhammadRayzaJamal/perpustakaan/issues

---

**Happy Coding! 📚**
