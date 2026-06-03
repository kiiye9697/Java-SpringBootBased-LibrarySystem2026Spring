package com.example.library.service.impl;

import com.example.library.dto.BorrowRecordDTO;
import com.example.library.entity.Book;
import com.example.library.entity.BorrowRecord;
import com.example.library.repository.BookRepository;
import com.example.library.repository.BorrowRecordRepository;
import com.example.library.service.BorrowRecordService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BorrowRecordServiceImpl implements BorrowRecordService {

    private final BorrowRecordRepository borrowRecordRepository;
    private final BookRepository bookRepository;

    @Override
    @Transactional
    public BorrowRecord borrowBook(BorrowRecordDTO borrowRecordDTO) {
        Book book = bookRepository.findById(borrowRecordDTO.getBookId())
                .orElseThrow(() -> new RuntimeException("图书不存在: " + borrowRecordDTO.getBookId()));

        if (book.getStock() <= 0) {
            throw new RuntimeException("该图书库存不足");
        }

        book.setStock(book.getStock() - 1);
        if (book.getStock() == 0) {
            book.setAvailable(false);
        }
        bookRepository.save(book);

        BorrowRecord record = new BorrowRecord();
        record.setBook(book);
        record.setBorrowerName(borrowRecordDTO.getBorrowerName());
        record.setBorrowDate(borrowRecordDTO.getBorrowDate());
        record.setReturned(false);

        BorrowRecord savedRecord = borrowRecordRepository.save(record);
        log.info("借阅成功: {} - {}", book.getTitle(), borrowRecordDTO.getBorrowerName());
        return savedRecord;
    }

    @Override
    @Transactional
    public BorrowRecord returnBook(Long recordId) {
        BorrowRecord record = borrowRecordRepository.findById(recordId)
                .orElseThrow(() -> new RuntimeException("借阅记录不存在: " + recordId));

        if (record.getReturned()) {
            throw new RuntimeException("该图书已归还");
        }

        Book book = record.getBook();
        book.setStock(book.getStock() + 1);
        book.setAvailable(true);
        bookRepository.save(book);

        record.setReturned(true);
        record.setReturnDate(LocalDate.now());

        BorrowRecord updatedRecord = borrowRecordRepository.save(record);
        log.info("归还成功: {} - {}", book.getTitle(), record.getBorrowerName());
        return updatedRecord;
    }

    @Override
    public BorrowRecord getRecordById(Long id) {
        return borrowRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("借阅记录不存在: " + id));
    }

    @Override
    public List<BorrowRecord> getAllRecords() {
        return borrowRecordRepository.findAll();
    }

    @Override
    public List<BorrowRecord> getBorrowingRecords() {
        return borrowRecordRepository.findByReturnedFalse();
    }

    @Override
    public List<BorrowRecord> searchRecords(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return borrowRecordRepository.findAll();
        }
        return borrowRecordRepository.findByBorrowerNameContaining(keyword);
    }

    @Override
    @Transactional
    public void deleteRecord(Long id) {
        BorrowRecord record = getRecordById(id);
        borrowRecordRepository.delete(record);
        log.info("借阅记录删除成功: {}", id);
    }
}
