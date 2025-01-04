package be.vives.ti.reviews.repository;

import be.vives.ti.reviews.domain.Movie;
import be.vives.ti.reviews.domain.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Integer> {


}
