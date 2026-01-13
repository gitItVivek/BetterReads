package com.betterReadsbase.repository;

import com.betterReadsbase.entity.Author;
import com.betterReadsbase.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // Optional: search by title or ISBN
    List<Book> findByTitleContainingIgnoreCase(String title);
    Book findByIsbn(String isbn);

    Optional<Book> findByTitle(String title);

}