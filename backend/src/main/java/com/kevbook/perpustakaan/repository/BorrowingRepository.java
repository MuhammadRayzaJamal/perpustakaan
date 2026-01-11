package com.kevbook.perpustakaan.repository;

import com.kevbook.perpustakaan.model.Borrowing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BorrowingRepository extends JpaRepository<Borrowing, Long> {
    List<Borrowing> findByMemberId(Long memberId);
    List<Borrowing> findByBookId(Long bookId);
    List<Borrowing> findByStatus(String status);
    List<Borrowing> findByMemberIdAndStatus(Long memberId, String status);
}
