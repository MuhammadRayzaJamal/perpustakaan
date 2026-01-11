# KEVBOOK Library - Java Desktop Application

## Cara Menjalankan Aplikasi

### 1. Download Library JSON
Pertama, download library JSON yang dibutuhkan:
```
download-json-lib.bat
```

Atau download manual dari:
https://repo1.maven.org/maven2/org/json/json/20230227/json-20230227.jar

Letakkan file `json-20230227.jar` di folder `frontend-java`.

### 2. Compile Aplikasi
Jalankan script compile:
```
compile.bat
```

### 3. Jalankan Backend Server
Pastikan backend Spring Boot sudah berjalan:
```
cd ..\backend\target
java -jar perpustakaan-1.0.0.jar
```

Atau gunakan:
```
..\run-backend.bat
```

### 4. Jalankan Aplikasi Desktop
Setelah backend berjalan, jalankan aplikasi desktop:
```
run.bat
```

## Login Credentials

- **Username**: rayza
- **Password**: 12345

## Fitur

- ✅ Login dengan autentikasi
- ✅ Dashboard dengan 3 tab utama
- ✅ Daftar Buku (Books)
- ✅ Data Anggota (Members)  
- ✅ Peminjaman Buku (Borrowings)
- ✅ Refresh data secara real-time
- ✅ UI modern dengan gradient background
- ✅ Responsive table display

## Troubleshooting

### Error: json-20230227.jar not found
Jalankan `download-json-lib.bat` atau download manual dari Maven Central.

### Error: Backend tidak bisa diakses
Pastikan backend Spring Boot sudah berjalan di http://localhost:8080

### Error: Class not found
Jalankan `compile.bat` untuk compile ulang aplikasi.
