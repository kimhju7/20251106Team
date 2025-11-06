package com.example.review.repository;

import com.example.review.model.Review;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class rvice {
    private final ReviewRepository reviewRepository;

    public List<Review> getReviews(Long productId) {
        return reviewRepository.findByProductId(productId);
    }

    public Review addReview(Long productId, String content) {
        Review review = Review.builder()
                .productId(productId)
                .content(content)
                .build();
        return reviewRepository.save(review);
    }

    public long getReviewCount(Long productId) {
        return reviewRepository.countByProductId(productId);
    }
}
