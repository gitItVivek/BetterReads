package com.betterReadsbase.repository;

import com.betterReadsbase.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    // Optional: find all reviews for a book or user
    List<Review> findByBookId(Long bookId);
    List<Review> findByUserId(Long userId);
}