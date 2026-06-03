package com.example.library.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BorrowRecordDTO {

    private Long id;

    @NotNull(message = "图书ID不能为空")
    private Long bookId;

    private String bookTitle;

    @NotBlank(message = "借阅人不能为空")
    private String borrowerName;

    @NotNull(message = "借阅日期不能为空")
    private LocalDate borrowDate;

    private LocalDate returnDate;

    private Boolean returned;
}
