package com.example.library.controller;

import com.example.library.dto.ApiResponse;
import com.example.library.dto.BorrowRecordDTO;
import com.example.library.entity.BorrowRecord;
import com.example.library.service.BorrowRecordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrows")
@RequiredArgsConstructor
public class BorrowRecordController {

    private final BorrowRecordService borrowRecordService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<BorrowRecord>>> getAllRecords() {
        List<BorrowRecord> records = borrowRecordService.getAllRecords();
        return ResponseEntity.ok(ApiResponse.success(records));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BorrowRecord>> getRecordById(@PathVariable Long id) {
        BorrowRecord record = borrowRecordService.getRecordById(id);
        return ResponseEntity.ok(ApiResponse.success(record));
    }

    @GetMapping("/borrowing")
    public ResponseEntity<ApiResponse<List<BorrowRecord>>> getBorrowingRecords() {
        List<BorrowRecord> records = borrowRecordService.getBorrowingRecords();
        return ResponseEntity.ok(ApiResponse.success(records));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<BorrowRecord>>> searchRecords(@RequestParam String keyword) {
        List<BorrowRecord> records = borrowRecordService.searchRecords(keyword);
        return ResponseEntity.ok(ApiResponse.success(records));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BorrowRecord>> borrowBook(@Valid @RequestBody BorrowRecordDTO borrowRecordDTO) {
        BorrowRecord record = borrowRecordService.borrowBook(borrowRecordDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("借阅成功", record));
    }

    @PutMapping("/{id}/return")
    public ResponseEntity<ApiResponse<BorrowRecord>> returnBook(@PathVariable Long id) {
        BorrowRecord record = borrowRecordService.returnBook(id);
        return ResponseEntity.ok(ApiResponse.success("归还成功", record));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteRecord(@PathVariable Long id) {
        borrowRecordService.deleteRecord(id);
        return ResponseEntity.ok(ApiResponse.success("借阅记录删除成功", null));
    }
}
