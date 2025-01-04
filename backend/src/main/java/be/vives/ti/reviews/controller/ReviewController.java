package be.vives.ti.reviews.controller;

import be.vives.ti.reviews.repository.ReviewRepository;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(exposedHeaders = "*")
public class ReviewController {

    private final ReviewRepository reviewRepository;

    public ReviewController(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    @DeleteMapping("/{reviewId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReview(@PathVariable("reviewId") Integer reviewerId) {
        try {
            reviewRepository.deleteById(reviewerId);
        } catch (EmptyResultDataAccessException e) {
            // ok
        }
    }


}
