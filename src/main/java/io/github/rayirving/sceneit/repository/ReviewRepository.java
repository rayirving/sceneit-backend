package io.github.rayirving.sceneit.repository;

import io.github.rayirving.sceneit.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface ReviewRepository extends JpaRepository<Review, UUID> {
    List<Review> findByMovie_MovieIdOrderByCreatedAtDesc(String movieId);

    long countByMovie_MovieId(String movieId);

    @Query(nativeQuery = true, value =
    """
    SELECT AVG(rating) FROM reviews WHERE movie_id = :movieId
    """
    )
    Double averageRatingForMovie(String movieId);

    List<Review> findByUser_UserIdOrderByCreatedAtDesc(UUID userId);

    List<Review> findTop20ByOrderByCreatedAtDesc();
}
