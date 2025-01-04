package be.vives.ti.reviews.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "reviews")
public class Review extends BaseEntity {

    @NotNull
    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "reviewer_id")
    private Reviewer reviewer;

    @NotNull
    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "movie_id")
    private Movie movie;

    @NotNull
    @Min(value = 0, message = "Rating can't be negative")
    @Max(value = 10, message = "Rating can't be higher than 10")
    private int rating;

    @Size(max = 200, message = "Opinion may not be longer than 200 characters.")
    private String opinion;

    protected Review(){}

    public Review(Reviewer reviewer, Movie movie, int rating, String opinion) {
        this.reviewer = reviewer;
        this.movie = movie;
        this.rating = rating;
        this.opinion = opinion;
    }

    public Review(Movie movie, int rating, String opinion) {
        this.movie = movie;
        this.rating = rating;
        this.opinion = opinion;
    }

    public Reviewer getReviewer() {
        return reviewer;
    }

    public void setReviewer(Reviewer reviewer) {
        this.reviewer = reviewer;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getOpinion() {
        return opinion;
    }

    public void setOpinion(String opinion) {
        this.opinion = opinion;
    }

    @Override
    public String toString() {
        return "Review{" +
                "reviewerID=" + reviewer.id.toString() +
                ", movie=" + movie +
                ", rating=" + rating +
                ", id=" + id +
                '}';
    }
}
