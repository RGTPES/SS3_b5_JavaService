package org.example.ss3_b5_javaservice.repository;

import org.example.ss3_b5_javaservice.model.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface    BookRepository  extends JpaRepository<Book,Long> {
    @Query("select b from Book b where lower(b.author) like lower(concat('%', :author, '%'))")
    List<Book> searchByAuthor(@Param("author") String author);

}
