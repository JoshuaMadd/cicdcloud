package be.vives.ti.reviews.controller;

import be.vives.ti.reviews.domain.Movie;
import be.vives.ti.reviews.domain.Review;
import be.vives.ti.reviews.domain.Reviewer;
import be.vives.ti.reviews.exception.ResourceNotFoundException;
import be.vives.ti.reviews.repository.MovieRepository;
import be.vives.ti.reviews.repository.ReviewerRepository;
import be.vives.ti.reviews.request.ReviewRequest;
import be.vives.ti.reviews.request.ReviewerRequest;
import be.vives.ti.reviews.response.ReviewerResponse;
import be.vives.ti.reviews.response.ReviewerWithReviewsResponse;
import jakarta.validation.Valid;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/reviewers")
@CrossOrigin(exposedHeaders = "*")
public class ReviewerController {

    private final ReviewerRepository reviewerRepository;
    private final MovieRepository movieRepository;

    public ReviewerController(ReviewerRepository reviewerRepository, MovieRepository movieRepository) {
        this.reviewerRepository = reviewerRepository;
        this.movieRepository = movieRepository;
    }

    @GetMapping
    public Page<ReviewerResponse> findAllReviewers(Pageable pageable){
        return reviewerRepository.findAll(pageable).map(ReviewerResponse::new);
    }

    @GetMapping("/{reviewerId}")
    public ReviewerResponse retrieveReviewerById(@PathVariable(name = "reviewerId") Integer reviewerId) {
        return new ReviewerResponse(reviewerRepository.findById(reviewerId).orElseThrow(() -> new ResourceNotFoundException(reviewerId.toString(), "reviewer")));
    }

    @GetMapping("/{reviewerId}/reviews")
    public ReviewerWithReviewsResponse retrieveReviewerByIdWithReviews(@PathVariable(name = "reviewerId") Integer reviewerId) {
        return new ReviewerWithReviewsResponse(reviewerRepository.findById(reviewerId).orElseThrow(() -> new ResourceNotFoundException(reviewerId.toString(), "reviewer")));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Object> createReviewer(@RequestBody @Valid ReviewerRequest reviewerRequest) {
        Reviewer reviewer = new Reviewer(
                reviewerRequest.getUsername(),
                reviewerRequest.getFirstName(),
                reviewerRequest.getLastName(),
                reviewerRequest.getBirthDate()
        );
        Reviewer r = reviewerRepository.save(reviewer);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(r.getId())
                .toUri();

        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{reviewerId}")
    public ReviewerResponse putReviewer(@PathVariable(name = "reviewerId") Integer reviewerId,
                                    @RequestBody @Valid ReviewerRequest reviewerRequest) {
        Reviewer reviewer = reviewerRepository.findById(reviewerId).orElseThrow(() -> new ResourceNotFoundException(reviewerId.toString(), "reviewer"));

        reviewer.setUsername(reviewerRequest.getUsername());
        reviewer.setFirstName(reviewerRequest.getFirstName());
        reviewer.setLastName(reviewerRequest.getLastName());
        reviewer.setBirthDate(reviewerRequest.getBirthDate());

        return new ReviewerResponse(reviewerRepository.save(reviewer));
    }

    @PatchMapping("/{reviewerId}")
    public ReviewerResponse patchReviewer(@PathVariable("reviewerId") Integer reviewerId,
                                      @RequestBody ReviewerRequest reviewerRequest) {
        Reviewer reviewer = reviewerRepository.findById(reviewerId).orElseThrow(() -> new ResourceNotFoundException(reviewerId.toString(), "reviewer"));
        if (reviewerRequest.getUsername() != null) {
            reviewer.setUsername(reviewerRequest.getUsername());
        }
        if (reviewerRequest.getFirstName() != null) {
            reviewer.setFirstName(reviewerRequest.getFirstName());
        }
        if (reviewerRequest.getLastName() != null) {
            reviewer.setLastName(reviewerRequest.getLastName());
        }
        if (reviewerRequest.getBirthDate() != null) {
            reviewer.setBirthDate(reviewerRequest.getBirthDate());
        }

        return new ReviewerResponse(reviewerRepository.save(reviewer));
    }

    @DeleteMapping("/{reviewerId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReviewer(@PathVariable("reviewerId") Integer reviewerId) {
        reviewerRepository.findById(reviewerId).orElseThrow(() -> new ResourceNotFoundException(reviewerId.toString(), "reviewer"));
        try {
            reviewerRepository.deleteById(reviewerId);
        } catch (EmptyResultDataAccessException e) {
            // ok
        }
    }

    @PostMapping("/{reviewerId}/reviews")
    @ResponseStatus(HttpStatus.CREATED)
    public void addReview(@PathVariable(name = "reviewerId") Integer reviewerId, @RequestBody @Valid ReviewRequest reviewRequest){
        Reviewer reviewer = reviewerRepository.findById(reviewerId).orElseThrow(() -> new ResourceNotFoundException(reviewerId.toString(), "reviewer"));
        Movie movie = movieRepository.findById(reviewRequest.getMovieId()).orElseThrow(() -> new ResourceNotFoundException(reviewRequest.getMovieId().toString(), "movie"));
        Review review = new Review(movie, reviewRequest.getRating(), reviewRequest.getOpinion());

        reviewer.addReview(review);
        reviewerRepository.save(reviewer);
    }





}
