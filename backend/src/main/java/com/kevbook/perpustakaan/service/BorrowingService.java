package com.kevbook.perpustakaan.service;

import com.kevbook.perpustakaan.model.Book;
import com.kevbook.perpustakaan.model.Borrowing;
import com.kevbook.perpustakaan.model.Member;
import com.kevbook.perpustakaan.repository.BorrowingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
public class BorrowingService {
    
    @Autowired
    private BorrowingRepository borrowingRepository;
    
    @Autowired
    private BookService bookService;
    
    @Autowired
    private MemberService memberService;
    
    public List<Borrowing> getAllBorrowings() {
        return borrowingRepository.findAll();
    }
    
    public Optional<Borrowing> getBorrowingById(Long id) {
        return borrowingRepository.findById(id);
    }
    
    public List<Borrowing> getBorrowingsByMemberId(Long memberId) {
        return borrowingRepository.findByMemberId(memberId);
    }
    
    public List<Borrowing> getBorrowingsByBookId(Long bookId) {
        return borrowingRepository.findByBookId(bookId);
    }
    
    public List<Borrowing> getActiveBorrowings() {
        return borrowingRepository.findByStatus("BORROWED");
    }
    
    @Transactional
    public Borrowing borrowBook(Long bookId, Long memberId) {
        Optional<Book> bookOpt = bookService.getBookById(bookId);
        Optional<Member> memberOpt = memberService.getMemberById(memberId);
        
        if (bookOpt.isEmpty() || memberOpt.isEmpty()) {
            throw new RuntimeException("Buku atau Member tidak ditemukan");
        }
        
        Book book = bookOpt.get();
        Member member = memberOpt.get();
        
        if (book.getAvailable() <= 0) {
            throw new RuntimeException("Buku tidak tersedia");
        }
        
        if (!member.getActive()) {
            throw new RuntimeException("Member tidak aktif");
        }
        
        // Kurangi stok buku
        book.setAvailable(book.getAvailable() - 1);
        bookService.saveBook(book);
        
        // Buat record peminjaman
        Borrowing borrowing = new Borrowing();
        borrowing.setBook(book);
        borrowing.setMember(member);
        
        return borrowingRepository.save(borrowing);
    }
    
    @Transactional
    public Borrowing returnBook(Long borrowingId) {
        Optional<Borrowing> borrowingOpt = borrowingRepository.findById(borrowingId);
        
        if (borrowingOpt.isEmpty()) {
            throw new RuntimeException("Peminjaman tidak ditemukan");
        }
        
        Borrowing borrowing = borrowingOpt.get();
        
        if ("RETURNED".equals(borrowing.getStatus())) {
            throw new RuntimeException("Buku sudah dikembalikan");
        }
        
        // Update status dan tanggal pengembalian
        borrowing.setReturnDate(LocalDate.now());
        borrowing.setStatus("RETURNED");
        
        // Hitung denda jika terlambat
        if (LocalDate.now().isAfter(borrowing.getDueDate())) {
            long daysLate = ChronoUnit.DAYS.between(borrowing.getDueDate(), LocalDate.now());
            borrowing.setFine((int) (daysLate * 2000)); // Denda Rp 2000 per hari
        }
        
        // Kembalikan stok buku
        Book book = borrowing.getBook();
        book.setAvailable(book.getAvailable() + 1);
        bookService.saveBook(book);
        
        return borrowingRepository.save(borrowing);
    }
}
