package be.vives.ti.reviews.response;

import be.vives.ti.reviews.domain.Review;
import be.vives.ti.reviews.domain.Reviewer;

import java.util.List;
import java.util.stream.Collectors;

public class ReviewerWithReviewsResponse extends ReviewerResponse {

    private List<Review> reviews;

    public ReviewerWithReviewsResponse(Reviewer reviewer) {
        super(reviewer);
        this.reviews = reviewer.getReviews();
    }

    public List<ReviewResponseWithMovie> getReviews() {
        return reviews.stream().map(ReviewResponseWithMovie::new).collect(Collectors.toList());
    }
}
