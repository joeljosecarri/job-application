package com.embarkx.firstJobApp.review;

import java.util.List;

public interface ReviewService {

    public List<Review> getAllReviews(Long id);

    public Boolean addReview(Long id, Review review);

     public Boolean updateReview(Long id, Long reviewId, Review review);

     public Boolean deleteReview(Long id, Long reviewId);

}

/*
GET /companies/{companyId}/reviews
GET /companies/{companyId}/reviews/{reviewId}
POST /companies/{companyId}/reviews
PUT /companies/{companyId}/reviews/{reviewId}
DELETE /companies/{companyId}/reviews/{reviewId}
 */
