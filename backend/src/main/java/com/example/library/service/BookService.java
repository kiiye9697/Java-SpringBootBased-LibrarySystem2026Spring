package com.example.library.service;

import com.example.library.dto.BookDTO;
import com.example.library.entity.Book;

import java.util.List;

public interface BookService {
    
    Book saveBook(BookDTO bookDTO);
    
    Book getBookById(Long id);
    
    List<Book> getAllBooks();
    
    List<Book> searchBooks(String keyword);
    
    Book updateBook(Long id, BookDTO bookDTO);
    
    void deleteBook(Long id);
    
    List<Book> getAvailableBooks();
}
