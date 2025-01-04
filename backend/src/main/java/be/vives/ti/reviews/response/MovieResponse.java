package be.vives.ti.reviews.response;

import be.vives.ti.reviews.domain.Movie;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.time.Duration;
import java.time.LocalDate;

public class MovieResponse {

    private Integer id;
    private String title;
    private LocalDate releaseDate;
    private String director;
    public Long durationInMinutes;
    public int reviewCount;

    public MovieResponse(Movie movie) {
        this.id = movie.getId();
        this.title = movie.getTitle();
        this.releaseDate = movie.getReleaseDate();
        this.director = movie.getDirector();
        this.durationInMinutes = movie.getDuration().toMinutes();
        this.reviewCount = movie.getReviews().size();
    }

    public Integer getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public String getDirector() {
        return director;
    }

    public Long getDurationInMinutes() {
        return durationInMinutes;
    }
}
