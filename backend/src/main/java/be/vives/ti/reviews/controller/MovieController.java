package be.vives.ti.reviews.controller;

import be.vives.ti.reviews.domain.Movie;
import be.vives.ti.reviews.exception.ResourceNotFoundException;
import be.vives.ti.reviews.repository.MovieRepository;
import be.vives.ti.reviews.request.MovieRequest;
import be.vives.ti.reviews.response.MovieResponse;
import be.vives.ti.reviews.response.MovieWithReviewsResponse;
import jakarta.validation.Valid;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.Duration;

@RestController
@RequestMapping("/api/movies")
@CrossOrigin(exposedHeaders = "*")
public class MovieController {

    private final MovieRepository movieRepository;

    public MovieController(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }


    @GetMapping
    public Page<MovieResponse> findAllMovies(@RequestParam(required = false) String search, Pageable pageable){
        if (search != null && !search.isEmpty()) {
            return movieRepository.findByTitleContainingIgnoreCase(search, pageable)
                    .map(MovieResponse::new);
        }
        return movieRepository.findAll(pageable).map(MovieResponse::new);
    }

    @GetMapping("/{movieId}")
    public MovieResponse retrieveMovieById(@PathVariable(name = "movieId") Integer movieId) {
        return new MovieResponse(movieRepository.findById(movieId).orElseThrow(() -> new ResourceNotFoundException(movieId.toString(), "movie")));
    }

    @GetMapping("/{movieId}/reviews")
    public MovieWithReviewsResponse retrieveMovieByIdWithReviews(@PathVariable(name = "movieId") Integer movieId) {
        return new MovieWithReviewsResponse(movieRepository.findById(movieId).orElseThrow(() -> new ResourceNotFoundException(movieId.toString(), "movie")));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Object> createMovie(@RequestBody @Valid MovieRequest movieRequest) {
        Movie movie = new Movie(
                movieRequest.getTitle(),
                movieRequest.getDescription(),
                movieRequest.getReleaseDate(),
                movieRequest.getDirector(),
                Duration.ofMinutes(movieRequest.getDurationInMinutes())
        );
        Movie m = movieRepository.save(movie);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(m.getId())
                .toUri();

        return ResponseEntity.created(location).build();
    }

    @DeleteMapping("/{movieId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMovie(@PathVariable("movieId") Integer movieId) {
        try {
            movieRepository.deleteById(movieId);
        } catch (EmptyResultDataAccessException e) {
            // ok
        }
    }
}
