package org.example.ss3_b5_javaservice.service;

import org.example.ss3_b5_javaservice.model.entity.Book;

import java.util.List;

public interface IBookService {
 List<Book> getBooks(String author);
 List<Book> getAllBook();
 Book getBookById(Long id);
 Book addBook(Book book);
 Book updateBook(Long id, Book book);
 boolean deleteBookById(Long id);
 List<Book> findBooksByAuthor(String author);


}
