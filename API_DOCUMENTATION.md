# API Documentation - KEVBOOK Library System

Base URL: `http://localhost:8080/api`

## Authentication

### Login
**POST** `/auth/login`

Request Body:
```json
{
  "username": "rayza",
  "password": "12345"
}
```

Success Response (200):
```json
{
  "success": true,
  "message": "Login berhasil",
  "user": {
    "id": 1,
    "username": "rayza",
    "role": "ADMIN"
  }
}
```

Error Response (401):
```json
{
  "success": false,
  "message": "Username atau password salah"
}
```

---

## Books API

### Get All Books
**GET** `/books`

Response (200):
```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "title": "Laskar Pelangi",
      "author": "Andrea Hirata",
      "isbn": "978-979-3062-79-2",
      "publisher": "Bentang Pustaka",
      "publishYear": 2005,
      "category": "Fiksi",
      "description": "Kisah inspiratif...",
      "pages": 529,
      "language": "Indonesia",
      "stock": 5,
      "available": 5,
      "coverImage": "https://example.com/cover.jpg",
      "createdAt": "2026-01-10"
    }
  ],
  "total": 15
}
```

### Get Book by ID
**GET** `/books/{id}`

Response (200):
```json
{
  "success": true,
  "data": {
    "id": 1,
    "title": "Laskar Pelangi",
    ...
  }
}
```

### Create Book
**POST** `/books`

Request Body:
```json
{
  "title": "Judul Buku",
  "author": "Nama Penulis",
  "isbn": "978-XXX-XXXX-XX-X",
  "publisher": "Penerbit",
  "publishYear": 2025,
  "category": "Fiksi",
  "description": "Deskripsi buku...",
  "pages": 300,
  "language": "Indonesia",
  "stock": 10,
  "available": 10,
  "coverImage": "https://example.com/cover.jpg"
}
```

Success Response (201):
```json
{
  "success": true,
  "message": "Buku berhasil ditambahkan",
  "data": { ... }
}
```

### Update Book
**PUT** `/books/{id}`

Request Body: (sama seperti Create Book)

Success Response (200):
```json
{
  "success": true,
  "message": "Buku berhasil diupdate",
  "data": { ... }
}
```

### Delete Book
**DELETE** `/books/{id}`

Success Response (200):
```json
{
  "success": true,
  "message": "Buku berhasil dihapus"
}
```

### Search Books
**GET** `/books/search?title={title}&author={author}`

Parameters:
- `title` (optional): Search by title
- `author` (optional): Search by author

Response: Same as Get All Books

### Get Books by Category
**GET** `/books/category/{category}`

Response: Same as Get All Books

### Get Available Books
**GET** `/books/available`

Response: Same as Get All Books (only with available > 0)

---

## Members API

### Get All Members
**GET** `/members`

Response (200):
```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "name": "John Doe",
      "email": "john@example.com",
      "phone": "08123456789",
      "address": "Jl. Example No. 123",
      "memberId": "MBR123456789",
      "joinDate": "2026-01-10",
      "active": true
    }
  ],
  "total": 10
}
```

### Get Member by ID
**GET** `/members/{id}`

Response (200):
```json
{
  "success": true,
  "data": { ... }
}
```

### Create Member
**POST** `/members`

Request Body:
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "phone": "08123456789",
  "address": "Jl. Example No. 123"
}
```

Success Response (201):
```json
{
  "success": true,
  "message": "Member berhasil ditambahkan",
  "data": { ... }
}
```

Validation Errors:
- Name: Cannot be empty
- Email: Cannot be empty, must be valid format, must be unique
- Phone: Cannot be empty

### Update Member
**PUT** `/members/{id}`

Request Body: (sama seperti Create Member)

### Delete Member
**DELETE** `/members/{id}`

### Get Active Members
**GET** `/members/active`

Response: Same as Get All Members (only active=true)

### Search Members
**GET** `/members/search?name={name}`

Parameter:
- `name`: Search by name (partial match)

Response: Same as Get All Members

---

## Borrowings API

### Get All Borrowings
**GET** `/borrowings`

Response (200):
```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "book": {
        "id": 1,
        "title": "Laskar Pelangi",
        ...
      },
      "member": {
        "id": 1,
        "name": "John Doe",
        ...
      },
      "borrowDate": "2026-01-10",
      "dueDate": "2026-01-24",
      "returnDate": null,
      "returned": false
    }
  ],
  "total": 12
}
```

### Get Borrowing by ID
**GET** `/borrowings/{id}`

Response (200):
```json
{
  "success": true,
  "data": { ... }
}
```

### Create Borrowing
**POST** `/borrowings`

Request Body:
```json
{
  "memberId": 1,
  "bookId": 1
}
```

Success Response (201):
```json
{
  "success": true,
  "message": "Peminjaman berhasil dicatat",
  "data": { ... }
}
```

Error Responses:
- 404: Member atau buku tidak ditemukan
- 400: Stok buku tidak tersedia

### Return Book
**PUT** `/borrowings/{id}/return`

Success Response (200):
```json
{
  "success": true,
  "message": "Buku berhasil dikembalikan",
  "data": { ... }
}
```

### Get Borrowings by Member
**GET** `/borrowings/member/{memberId}`

Response: Same as Get All Borrowings

### Get Borrowings by Book
**GET** `/borrowings/book/{bookId}`

Response: Same as Get All Borrowings

### Get Active Borrowings
**GET** `/borrowings/active`

Response: Same as Get All Borrowings (only returned=false)

### Get Overdue Borrowings
**GET** `/borrowings/overdue`

Response: Same as Get All Borrowings (only overdue items)

---

## Error Responses

### 400 Bad Request
```json
{
  "success": false,
  "message": "Validation error message"
}
```

### 404 Not Found
```json
{
  "success": false,
  "message": "Resource tidak ditemukan"
}
```

### 500 Internal Server Error
```json
{
  "timestamp": "2026-01-10T14:30:00.000+00:00",
  "status": 500,
  "error": "Internal Server Error",
  "path": "/api/..."
}
```

---

## Testing with cURL

### Test Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"rayza","password":"12345"}'
```

### Test Get Books
```bash
curl http://localhost:8080/api/books
```

### Test Create Book
```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test Book",
    "author": "Test Author",
    "isbn": "978-123-456-789-0",
    "publisher": "Test Publisher",
    "publishYear": 2025,
    "category": "Test",
    "description": "Test description",
    "pages": 100,
    "language": "Indonesia",
    "stock": 5,
    "available": 5,
    "coverImage": ""
  }'
```

### Test Create Member
```bash
curl -X POST http://localhost:8080/api/members \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "test@example.com",
    "phone": "08123456789",
    "address": "Test Address"
  }'
```

### Test Create Borrowing
```bash
curl -X POST http://localhost:8080/api/borrowings \
  -H "Content-Type: application/json" \
  -d '{
    "memberId": 1,
    "bookId": 1
  }'
```

---

**Last Updated**: January 10, 2026  
**API Version**: 1.0.0
