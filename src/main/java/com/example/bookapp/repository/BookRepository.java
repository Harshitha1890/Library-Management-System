package com.example.bookapp.repository;

import com.example.bookapp.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Custom query - INNER JOIN between books and authors (required by assignment)
    @Query("SELECT b FROM Book b INNER JOIN b.author a ORDER BY a.name, b.title")
    List<Book> findAllBooksWithAuthors();

    // Custom query - find books by genre
    List<Book> findByGenre(String genre);

    // Custom query - find books by author id
    @Query("SELECT b FROM Book b INNER JOIN b.author a WHERE a.id = :authorId")
    List<Book> findBooksByAuthorId(@Param("authorId") Long authorId);

    // Custom query - find books cheaper than a price
    @Query("SELECT b FROM Book b WHERE b.price < :price")
    List<Book> findBooksUnderPrice(@Param("price") double price);
}
