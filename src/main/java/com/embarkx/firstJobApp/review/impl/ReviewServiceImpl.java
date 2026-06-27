package com.embarkx.firstJobApp.review.impl;

import com.embarkx.firstJobApp.company.Company;
import com.embarkx.firstJobApp.company.CompanyRepository;
import com.embarkx.firstJobApp.company.CompanyService;
import com.embarkx.firstJobApp.review.Review;
import com.embarkx.firstJobApp.review.ReviewRepository;
import com.embarkx.firstJobApp.review.ReviewService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewServiceImpl implements ReviewService {

    private ReviewRepository reviewRepository;
    private CompanyService companyService;

    public ReviewServiceImpl(ReviewRepository reviewRepository, CompanyService companyService) {
        this.reviewRepository = reviewRepository;
        this.companyService = companyService;
    }

    @Override
    public List<Review> getAllReviews(Long id) {
        return reviewRepository.findByCompanyCompanyId(id);
    }

//    @Override
//    public Review getReviewById(Long id) {
//        return reviewRepository.findById(id).orElse(null);
//    }
//
    @Override
    public Boolean addReview(Long id, Review review) {
        Company company = companyService.findCompanyById(id);
        if (company != null) {
            review.setCompany(company);
            reviewRepository.save(review);
            return true;
        }
        return false;
    }

    @Override
    public Boolean updateReview(Long id, Long reviewId, Review updatedReview) {

        if (companyService.findCompanyById(id) != null && reviewRepository.existsById(reviewId)) {
            updatedReview.setReviewId(reviewId);
            updatedReview.setCompany(companyService.findCompanyById(id));
            reviewRepository.save(updatedReview);
            return true;
        }
        return false;
    }

    @Override
    public Boolean deleteReview(Long companyId, Long reviewId) {
        //Check if company and review exist
        //Remove the review from company
        //update the company
        //remove the review from review repo
        if (companyService.findCompanyById(companyId) != null && reviewRepository.existsById(reviewId)) {
            Review review = reviewRepository.findById(reviewId).orElse(null);

            Company company = companyService.findCompanyById(companyId);
            company.getReviews().remove(review);
            companyService.updateCompany(companyId, company);

            reviewRepository.deleteById(reviewId);

            return true;
        }

//        Optimized code when Cascade, Orphan and @Transaction is included
//        Company company = companyService.findCompanyById(companyId);
//        if (company != null) {
//            return company.getReviews().removeIf(review -> review.getReviewId().equals(reviewId));
//        }

        return false;
    }
}
