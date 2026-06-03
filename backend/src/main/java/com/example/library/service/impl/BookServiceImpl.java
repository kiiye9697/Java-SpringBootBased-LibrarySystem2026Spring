package com.example.library.service.impl;

import com.example.library.dto.BookDTO;
import com.example.library.entity.Book;
import com.example.library.repository.BookRepository;
import com.example.library.service.BookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    @Override
    @Transactional
    public Book saveBook(BookDTO bookDTO) {
        Book book = new Book();
        book.setTitle(bookDTO.getTitle());
        book.setAuthor(bookDTO.getAuthor());
        book.setIsbn(bookDTO.getIsbn());
        book.setPublishDate(bookDTO.getPublishDate());
        book.setDescription(bookDTO.getDescription());
        book.setStock(bookDTO.getStock());
        book.setCategory(bookDTO.getCategory());
        book.setAvailable(true);
        
        Book savedBook = bookRepository.save(book);
        log.info("图书保存成功: {}", savedBook.getTitle());
        return savedBook;
    }

    @Override
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("图书不存在: " + id));
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public List<Book> searchBooks(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return bookRepository.findAll();
        }
        List<Book> byTitle = bookRepository.findByTitleContaining(keyword);
        List<Book> byAuthor = bookRepository.findByAuthorContaining(keyword);
        
        return byTitle.stream()
                .filter(book -> !byAuthor.contains(book))
                .toList();
    }

    @Override
    @Transactional
    public Book updateBook(Long id, BookDTO bookDTO) {
        Book book = getBookById(id);
        book.setTitle(bookDTO.getTitle());
        book.setAuthor(bookDTO.getAuthor());
        book.setIsbn(bookDTO.getIsbn());
        book.setPublishDate(bookDTO.getPublishDate());
        book.setDescription(bookDTO.getDescription());
        book.setStock(bookDTO.getStock());
        book.setCategory(bookDTO.getCategory());
        
        Book updatedBook = bookRepository.save(book);
        log.info("图书更新成功: {}", updatedBook.getTitle());
        return updatedBook;
    }

    @Override
    @Transactional
    public void deleteBook(Long id) {
        Book book = getBookById(id);
        bookRepository.delete(book);
        log.info("图书删除成功: {}", book.getTitle());
    }

    @Override
    public List<Book> getAvailableBooks() {
        return bookRepository.findByAvailableTrue();
    }
}
