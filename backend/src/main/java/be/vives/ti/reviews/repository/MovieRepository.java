package be.vives.ti.reviews.repository;

import be.vives.ti.reviews.domain.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.nio.channels.FileChannel;
import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie, Integer> {

    Optional<Movie> findByTitle(String title);

    Page<Movie> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}
