package com.example.library.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookDTO {

    private Long id;

    @NotBlank(message = "书名不能为空")
    private String title;

    @NotBlank(message = "作者不能为空")
    private String author;

    private String isbn;

    @NotNull(message = "出版日期不能为空")
    private LocalDate publishDate;

    private String description;

    @NotNull(message = "库存数量不能为空")
    @Positive(message = "库存数量必须为正数")
    private Integer stock;

    private String category;
}
