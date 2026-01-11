# 📤 Cara Upload Project ke GitHub

## Pilihan 1: Upload Manual via Web Browser (MUDAH - TANPA GIT)

### Langkah 1: Siapkan File
1. Buka folder `c:\xampp\htdocs\perpus`
2. **PENTING**: Hapus folder-folder ini sebelum upload (terlalu besar):
   - `backend\target\classes`
   - `backend\target\generated-sources`
   - `backend\target\generated-test-sources`
   - `backend\target\maven-archiver`
   - `backend\target\maven-status`
   - `backend\target\test-classes`
   
   **SIMPAN FILE INI**:
   - `backend\target\perpustakaan-1.0.0.jar` ✅
   - `frontend-java\json-20230227.jar` ✅

3. Compress folder `perpus` menjadi ZIP

### Langkah 2: Upload ke GitHub
1. Buka browser dan login ke GitHub
2. Buka repository: https://github.com/MuhammadRayzaJamal/perpustakaan
3. Klik **"Add file"** → **"Upload files"**
4. Drag & drop file ZIP atau pilih files dari folder
5. Scroll ke bawah, isi **Commit message**:
   ```
   Initial commit: Java Swing Library Management System
   
   Features:
   - CRUD Buku dengan gambar cover
   - CRUD Anggota dengan validasi
   - CRUD Peminjaman dengan auto stock update
   - Spring Boot 3.2.1 backend
   - Java Swing desktop frontend
   - H2 in-memory database
   ```
6. Klik **"Commit changes"**
7. Done! ✅

---

## Pilihan 2: Install Git dan Push via Command Line

### Langkah 1: Download & Install Git
1. Download Git dari: https://git-scm.com/download/win
2. Jalankan installer
3. Pilih **default settings** untuk semua
4. **Penting**: Centang "Add to PATH"
5. Finish installation
6. **Restart VS Code** atau Command Prompt

### Langkah 2: Configure Git (First Time Only)
```cmd
git config --global user.name "MuhammadRayzaJamal"
git config --global user.email "your-email@example.com"
```

### Langkah 3: Push ke GitHub
```cmd
cd c:\xampp\htdocs\perpus

git init
git add .
git commit -m "Initial commit: Java Swing Library Management System"
git branch -M main
git remote add origin https://github.com/MuhammadRayzaJamal/perpustakaan.git
git push -u origin main --force
```

Jika diminta login:
- Username: `MuhammadRayzaJamal`
- Password: Gunakan **Personal Access Token** (bukan password biasa)

### Cara Buat Personal Access Token:
1. Buka: https://github.com/settings/tokens
2. Klik **"Generate new token"** → **"Classic"**
3. Centang **"repo"** scope
4. Klik **"Generate token"**
5. **COPY TOKEN** (hanya muncul sekali!)
6. Gunakan token ini sebagai password saat git push

---

## Pilihan 3: GitHub Desktop (USER FRIENDLY)

### Langkah 1: Install GitHub Desktop
1. Download dari: https://desktop.github.com/
2. Install dan login dengan akun GitHub

### Langkah 2: Clone Repository
1. Buka GitHub Desktop
2. File → Clone Repository
3. Pilih `MuhammadRayzaJamal/perpustakaan`
4. Pilih lokasi: `c:\xampp\htdocs\perpustakaan-github`
5. Clone

### Langkah 3: Copy Files
1. Copy semua file dari `c:\xampp\htdocs\perpus\` 
2. Paste ke `c:\xampp\htdocs\perpustakaan-github\`

### Langkah 4: Commit & Push
1. GitHub Desktop akan detect changes
2. Isi commit message di kiri bawah
3. Klik **"Commit to main"**
4. Klik **"Push origin"**
5. Done! ✅

---

## ❌ File yang TIDAK Perlu Di-upload

Sudah ada di `.gitignore`:
- `*.class` (compiled files)
- `backend/target/classes/`
- `backend/target/generated-*`
- `backend/target/maven-*`
- `backend/target/test-classes/`
- `*.mv.db` (database files)
- `.vscode/`
- `.idea/`

## ✅ File yang HARUS Di-upload

Essentials:
- ✅ `backend/src/` (source code)
- ✅ `backend/pom.xml`
- ✅ `backend/target/perpustakaan-1.0.0.jar` (executable)
- ✅ `frontend-java/*.java` (source code)
- ✅ `frontend-java/json-20230227.jar` (library)
- ✅ `frontend-java/*.bat` (scripts)
- ✅ `README.md`
- ✅ `INSTALLATION.md`
- ✅ `API_DOCUMENTATION.md`
- ✅ `.gitignore`

---

## 🔄 Update Code Nanti (Setelah Setup)

Setelah repository sudah terupload:

### Via Command Line:
```cmd
cd c:\xampp\htdocs\perpus
git add .
git commit -m "Update: fitur baru atau bug fix"
git push
```

### Via GitHub Desktop:
1. Buka GitHub Desktop
2. Akan auto-detect changes
3. Isi commit message
4. Klik "Commit" dan "Push"

---

## 🆘 Troubleshooting

### Error: "Git not found"
- Install Git dari link di atas
- Restart terminal/VS Code

### Error: "Permission denied"
- Gunakan Personal Access Token sebagai password
- Bukan password GitHub biasa

### Error: "Failed to push"
- Cek koneksi internet
- Gunakan `git push --force` jika repository kosong

### Error: "File too large"
- Hapus folder `target/classes`, `target/generated-*`
- GitHub limit: 100 MB per file

---

## 📝 Rekomendasi

**Untuk Pemula**: Gunakan **Pilihan 1** (Upload Manual via Browser)
- Paling mudah
- Tidak perlu install apapun
- Langsung dari browser

**Untuk Developer**: Gunakan **Pilihan 2** (Git Command Line)
- Lebih powerful
- Bisa track history
- Standard di industri

**Untuk User Friendly**: Gunakan **Pilihan 3** (GitHub Desktop)
- Visual interface
- Easy to use
- Good for beginners

---

**Good Luck! 🚀**
