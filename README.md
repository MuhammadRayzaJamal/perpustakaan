# KEVBOOK Library Management System

## 📚 Sistem Manajemen Perpustakaan

Aplikasi perpustakaan lengkap dengan backend Spring Boot dan frontend desktop Java Swing.

---

## 🚀 Cara Menjalankan Aplikasi

### 1️⃣ Jalankan Backend Server (Spring Boot)
```batch
cd backend
java -jar target\perpustakaan-1.0.0.jar
```

Backend akan berjalan di: **http://localhost:8080**

### 2️⃣ Jalankan Frontend Desktop (Java Swing)
```batch
run-frontend.bat
```

Atau manual:
```batch
cd frontend-java
javac -cp json-20231013.jar LoginFrame.java MainFrame.java
java -cp .;json-20231013.jar LoginFrame
```

---

## 🔐 Login Credentials

- **Username**: `rayza`
- **Password**: `12345`
- **Role**: ADMIN

---

## 💻 Teknologi yang Digunakan

### Backend (REST API):
- ☕ Java 17 (JDK 25)
- 🍃 Spring Boot 3.2.1
- 🗄️ H2 Database (In-Memory)
- 📦 Maven 3.9.9

### Frontend Desktop:
- ☕ Java Swing (GUI)
- 🌐 HTTP Client (untuk REST API)
- 📊 JTable (untuk tampilan data)

---

## 📋 Fitur Aplikasi

### ✅ Login System
- Login dengan username & password
- Session management
- Logout functionality

### 📚 Manajemen Buku
- Lihat daftar buku
- Data: ID, Judul, Penulis, ISBN, Kategori, Tahun, Stok, Tersedia
- 15 buku dummy sudah tersedia

### 👥 Manajemen Anggota
- Lihat daftar anggota perpustakaan
- Data: ID, Member ID, Nama, Email, Telepon, Alamat, Status
- 10 anggota dummy sudah tersedia

### 📋 Manajemen Peminjaman
- Lihat daftar peminjaman
- Data: ID, Buku, Peminjam, Tanggal Pinjam, Tanggal Kembali, Status
- 12 peminjaman dummy dengan status berbeda:
  - ✅ Dipinjam (5 data)
  - ✅ Dikembalikan (4 data)
  - ⚠️ Terlambat (3 data)

---

## 📡 REST API Endpoints

| Method | Endpoint | Deskripsi |
|--------|----------|-----------|
| POST | `/api/auth/login` | Login user |
| GET | `/api/books` | List semua buku |
| GET | `/api/members` | List semua anggota |
| GET | `/api/borrowings` | List semua peminjaman |

---

## 📁 Struktur Project

```
perpus/
├── backend/                    # Spring Boot Backend
│   ├── src/main/
│   │   ├── java/com/kevbook/perpustakaan/
│   │   │   ├── config/
│   │   │   │   ├── CorsConfig.java
│   │   │   │   └── DataInitializer.java
│   │   │   ├── controller/
│   │   │   │   ├── AuthController.java
│   │   │   │   ├── BookController.java
│   │   │   │   ├── MemberController.java
│   │   │   │   └── BorrowingController.java
│   │   │   ├── model/
│   │   │   │   ├── User.java
│   │   │   │   ├── Book.java
│   │   │   │   ├── Member.java
│   │   │   │   └── Borrowing.java
│   │   │   ├── repository/
│   │   │   │   ├── UserRepository.java
│   │   │   │   ├── BookRepository.java
│   │   │   │   ├── MemberRepository.java
│   │   │   │   └── BorrowingRepository.java
│   │   │   └── service/
│   │   └── resources/
│   │       └── application.properties
│   ├── pom.xml
│   └── target/
│       └── perpustakaan-1.0.0.jar
│
├── frontend-java/              # Java Swing Desktop Frontend
│   ├── LoginFrame.java         # Login GUI
│   ├── MainFrame.java          # Main Application GUI
│   └── json-20231013.jar       # JSON Library
│
└── run-frontend.bat            # Script untuk compile & run
```

---

## 🎨 Tampilan Aplikasi

### 🔐 Login Screen
- Gradient purple background
- Username & password fields
- Login button
- Status messages

### 📊 Main Dashboard
- Header dengan welcome message & logout button
- 3 Tab navigasi:
  - 📚 Daftar Buku
  - 👥 Anggota
  - 📋 Peminjaman
- Table view dengan data real-time dari backend
- Refresh button untuk reload data

---

## 🗄️ Database (H2 In-Memory)

**JDBC URL**: `jdbc:h2:mem:kevbookdb`  
**Username**: `sa`  
**Password**: *(empty)*

### Tables:
- `users` - Data user login
- `books` - Data buku
- `members` - Data anggota
- `borrowings` - Data peminjaman

---

## 🔧 Requirements

- ☕ Java JDK 17+ (Recommended: JDK 25)
- 📦 Maven 3.9+
- 🌐 Internet connection (untuk download JSON library)

---

## 📝 Notes

- Backend menggunakan **H2 in-memory database**, data akan hilang setelah server dimatikan
- Setiap kali aplikasi dijalankan, dummy data akan otomatis dibuat
- Frontend desktop berkomunikasi dengan backend melalui **REST API**
- Port default: **8080**

---

## 👨‍💻 Developer

Created by: **KEVBOOK Development Team**  
Version: **1.0.0**  
Date: **January 2026**

---

## 📞 Support

Jika ada pertanyaan atau masalah, silakan hubungi tim development.

**Happy Coding! 🚀**
