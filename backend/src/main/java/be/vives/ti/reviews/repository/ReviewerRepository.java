package be.vives.ti.reviews.repository;

import be.vives.ti.reviews.domain.Reviewer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReviewerRepository extends JpaRepository<Reviewer, Integer> {

    Optional<Reviewer> findByUsername(String username);

}
