package com.example.library.service;

import com.example.library.dto.BorrowRecordDTO;
import com.example.library.entity.BorrowRecord;

import java.util.List;

public interface BorrowRecordService {
    
    BorrowRecord borrowBook(BorrowRecordDTO borrowRecordDTO);
    
    BorrowRecord returnBook(Long recordId);
    
    BorrowRecord getRecordById(Long id);
    
    List<BorrowRecord> getAllRecords();
    
    List<BorrowRecord> getBorrowingRecords();
    
    List<BorrowRecord> searchRecords(String keyword);
    
    void deleteRecord(Long id);
}
