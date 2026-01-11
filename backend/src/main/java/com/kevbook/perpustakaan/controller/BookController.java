package com.kevbook.perpustakaan.controller;

import com.kevbook.perpustakaan.model.Book;
import com.kevbook.perpustakaan.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "*")
public class BookController {
    
    @Autowired
    private BookService bookService;
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllBooks() {
        List<Book> books = bookService.getAllBooks();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", books);
        response.put("total", books.size());
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getBookById(@PathVariable Long id) {
        return bookService.getBookById(id)
            .map(book -> {
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("data", book);
                return ResponseEntity.ok(response);
            })
            .orElseGet(() -> {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("message", "Buku tidak ditemukan");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            });
    }
    
    @GetMapping("/category/{category}")
    public ResponseEntity<Map<String, Object>> getBooksByCategory(@PathVariable String category) {
        List<Book> books = bookService.getBooksByCategory(category);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", books);
        response.put("total", books.size());
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchBooks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author) {
        List<Book> books;
        if (title != null) {
            books = bookService.searchBooksByTitle(title);
        } else if (author != null) {
            books = bookService.searchBooksByAuthor(author);
        } else {
            books = bookService.getAllBooks();
        }
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", books);
        response.put("total", books.size());
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/available")
    public ResponseEntity<Map<String, Object>> getAvailableBooks() {
        List<Book> books = bookService.getAvailableBooks();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", books);
        response.put("total", books.size());
        return ResponseEntity.ok(response);
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createBook(@Valid @RequestBody Book book) {
        Book savedBook = bookService.saveBook(book);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Buku berhasil ditambahkan");
        response.put("data", savedBook);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateBook(
            @PathVariable Long id, 
            @Valid @RequestBody Book book) {
        return bookService.getBookById(id)
            .map(existingBook -> {
                book.setId(id);
                Book updatedBook = bookService.saveBook(book);
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("message", "Buku berhasil diupdate");
                response.put("data", updatedBook);
                return ResponseEntity.ok(response);
            })
            .orElseGet(() -> {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("message", "Buku tidak ditemukan");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            });
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteBook(@PathVariable Long id) {
        return bookService.getBookById(id)
            .map(book -> {
                bookService.deleteBook(id);
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("message", "Buku berhasil dihapus");
                return ResponseEntity.ok(response);
            })
            .orElseGet(() -> {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("message", "Buku tidak ditemukan");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            });
    }
}
