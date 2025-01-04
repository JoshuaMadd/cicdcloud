package be.vives.ti.reviews.response;

import be.vives.ti.reviews.domain.Movie;
import be.vives.ti.reviews.domain.Review;

import java.util.List;
import java.util.stream.Collectors;

public class MovieWithReviewsResponse extends MovieResponse{

    private List<Review> reviews;

    public MovieWithReviewsResponse(Movie movie) {
        super(movie);
        this.reviews = movie.getReviews();
    }

    public List<ReviewResponseWithReviewer> getReviews() {
        return reviews.stream().map(ReviewResponseWithReviewer::new).collect(Collectors.toList());
    }
}