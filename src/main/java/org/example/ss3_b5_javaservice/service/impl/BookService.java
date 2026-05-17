package org.example.ss3_b5_javaservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.ss3_b5_javaservice.model.entity.Book;
import org.example.ss3_b5_javaservice.repository.BookRepository;
import org.example.ss3_b5_javaservice.service.IBookService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class BookService implements IBookService {

    private final BookRepository bookRepository;

    @Override
    public List<Book> getBooks(String author) {
        if (author == null || author.isBlank()) {
            return getAllBook();
        }
        return findBooksByAuthor(author);
    }

    @Override
    public List<Book> getAllBook() {
        return bookRepository.findAll();
    }

    @Override
    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    @Override
    public Book addBook(Book book) {
        return  bookRepository.save(book);
    }

    @Override
    public Book updateBook(Long id, Book book) {
        Book oldBook = getBookById(id);
        if(oldBook == null){
            throw new NoSuchElementException("Khong tim thay sach co id: " + id);
        }
        book.setId(id);
        return  bookRepository.save(book);
    }

    @Override
    public boolean deleteBookById(Long id) {
        Book oldBook = getBookById(id);
        if(oldBook == null){
            throw new NoSuchElementException("Khong tim thay sach co id: " + id);
        }
         bookRepository.delete(oldBook);
        return true;
    }

    @Override
    public List<Book> findBooksByAuthor(String author) {
        return bookRepository.searchByAuthor(author);
    }
}
