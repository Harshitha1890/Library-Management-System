package com.example.bookapp.repository;

import com.example.bookapp.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    // Custom query - find by email
    Author findByEmail(String email);

    // Custom query - find by nationality
    List<Author> findByNationality(String nationality);

    // Custom JPQL query - search by name containing keyword
    @Query("SELECT a FROM Author a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Author> searchByName(String keyword);
}
