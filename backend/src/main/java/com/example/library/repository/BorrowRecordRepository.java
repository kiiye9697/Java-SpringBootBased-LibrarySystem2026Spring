package com.example.library.repository;

import com.example.library.entity.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
    
    List<BorrowRecord> findByBorrowerNameContaining(String borrowerName);
    
    List<BorrowRecord> findByBookId(Long bookId);
    
    List<BorrowRecord> findByReturned(Boolean returned);
    
    List<BorrowRecord> findByReturnedFalse();
}
