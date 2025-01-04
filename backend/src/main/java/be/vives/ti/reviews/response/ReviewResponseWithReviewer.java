package be.vives.ti.reviews.response;

import be.vives.ti.reviews.domain.Review;

public class ReviewResponseWithReviewer {

    private String reviewer;
    private Integer reviewerId;
    private Integer rating;
    private String opinion;

    public ReviewResponseWithReviewer(Review review) {
        this.reviewer = review.getReviewer().getUsername();
        this.reviewerId = review.getReviewer().getId();
        this.rating = review.getRating();
        this.opinion = review.getOpinion();
    }

    public String getReviewer() {
        return reviewer;
    }

    public Integer getRating() {
        return rating;
    }

    public String getOpinion() {
        return opinion;
    }

    public Integer getReviewerId() { return reviewerId; }
}
