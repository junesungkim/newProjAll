package com.project.newprojall.service;

import com.project.newprojall.entity.Review;
import com.project.newprojall.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ReviewService {
    private final ReviewRepository reviewRepository;

    public Review save(Review review){
        return reviewRepository.save(review);
    }

    public Double reviewRating(Long book_id){
        return reviewRepository.findAverageRatingByBookId(book_id);
    }

    public void deleteReviewById(Long review_id){
        reviewRepository.deleteById(review_id);
    }
}
