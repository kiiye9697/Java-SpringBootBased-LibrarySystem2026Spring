package com.example.library.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "books")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "书名不能为空")
    @Column(nullable = false, length = 200)
    private String title;

    @NotBlank(message = "作者不能为空")
    @Column(nullable = false, length = 100)
    private String author;

    @Column(length = 50)
    private String isbn;

    @NotNull(message = "出版日期不能为空")
    @Column(nullable = false)
    private LocalDate publishDate;

    @Column(length = 500)
    private String description;

    @NotNull(message = "库存数量不能为空")
    @Positive(message = "库存数量必须为正数")
    @Column(nullable = false)
    private Integer stock;

    @Column(length = 100)
    private String category;

    @Column(nullable = false)
    private Boolean available = true;
}
