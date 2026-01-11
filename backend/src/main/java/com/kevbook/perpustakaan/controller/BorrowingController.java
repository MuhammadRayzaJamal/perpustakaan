package com.kevbook.perpustakaan.controller;

import com.kevbook.perpustakaan.model.Borrowing;
import com.kevbook.perpustakaan.service.BorrowingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/borrowings")
@CrossOrigin(origins = "*")
public class BorrowingController {
    
    @Autowired
    private BorrowingService borrowingService;
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllBorrowings() {
        List<Borrowing> borrowings = borrowingService.getAllBorrowings();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", borrowings);
        response.put("total", borrowings.size());
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getBorrowingById(@PathVariable Long id) {
        return borrowingService.getBorrowingById(id)
            .map(borrowing -> {
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("data", borrowing);
                return ResponseEntity.ok(response);
            })
            .orElseGet(() -> {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("message", "Peminjaman tidak ditemukan");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            });
    }
    
    @GetMapping("/member/{memberId}")
    public ResponseEntity<Map<String, Object>> getBorrowingsByMember(@PathVariable Long memberId) {
        List<Borrowing> borrowings = borrowingService.getBorrowingsByMemberId(memberId);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", borrowings);
        response.put("total", borrowings.size());
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/book/{bookId}")
    public ResponseEntity<Map<String, Object>> getBorrowingsByBook(@PathVariable Long bookId) {
        List<Borrowing> borrowings = borrowingService.getBorrowingsByBookId(bookId);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", borrowings);
        response.put("total", borrowings.size());
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/active")
    public ResponseEntity<Map<String, Object>> getActiveBorrowings() {
        List<Borrowing> borrowings = borrowingService.getActiveBorrowings();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", borrowings);
        response.put("total", borrowings.size());
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/borrow")
    public ResponseEntity<Map<String, Object>> borrowBook(
            @RequestParam Long bookId,
            @RequestParam Long memberId) {
        try {
            Borrowing borrowing = borrowingService.borrowBook(bookId, memberId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Buku berhasil dipinjam");
            response.put("data", borrowing);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }
    
    @PostMapping("/return/{borrowingId}")
    public ResponseEntity<Map<String, Object>> returnBook(@PathVariable Long borrowingId) {
        try {
            Borrowing borrowing = borrowingService.returnBook(borrowingId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Buku berhasil dikembalikan");
            response.put("data", borrowing);
            if (borrowing.getFine() > 0) {
                response.put("fine", borrowing.getFine());
                response.put("fineMessage", "Denda keterlambatan: Rp " + borrowing.getFine());
            }
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }
}
