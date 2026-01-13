package com.betterReadsbase.service;

import com.betterReadsbase.entity.Review;
import com.betterReadsbase.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public List<Review> getAllReviews() {
        log.debug("Fetching all reviews");
        return reviewRepository.findAll();
    }

    public Review getReviewById(Long id) {
        log.debug("Fetching review by id: {}", id);
        return reviewRepository.findById(id).orElse(null);
    }

    public Review createReview(Review review) {
        log.info("Creating review for book id {} by user id {}",
                review.getBook().getId(), review.getUser().getId());
        return reviewRepository.save(review);
    }

    public Review updateReview(Long id, Review updatedReview) {
        log.info("Updating review with id: {}", id);
        return reviewRepository.findById(id)
                .map(review -> {
                    review.setRating(updatedReview.getRating());
                    review.setComment(updatedReview.getComment());
                    return reviewRepository.save(review);
                }).orElse(null);
    }

    public void deleteReview(Long id) {
        log.warn("Deleting review with id: {}", id);
        reviewRepository.deleteById(id);
    }

    public List<Review> getReviewsByBookId(Long bookId) {
        log.debug("Fetching reviews for book id: {}", bookId);
        return reviewRepository.findByBookId(bookId);
    }

    public List<Review> getReviewsByUserId(Long userId) {
        log.debug("Fetching reviews by user id: {}", userId);
        return reviewRepository.findByUserId(userId);
    }
}