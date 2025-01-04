package be.vives.ti.reviews.response;

import be.vives.ti.reviews.domain.Review;

public class ReviewResponseWithMovie {

    private String movie;
    private Integer rating;
    private String opinion;

    public ReviewResponseWithMovie(Review review) {
        this.movie = review.getMovie().getTitle();
        this.rating = review.getRating();
        this.opinion = review.getOpinion();
    }

    public String getMovie() {
        return movie;
    }

    public Integer getRating() {
        return rating;
    }

    public String getOpinion() {
        return opinion;
    }
}
