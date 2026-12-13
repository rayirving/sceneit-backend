package io.github.rayirving.sceneit.repository;

import io.github.rayirving.sceneit.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface MovieRepository extends JpaRepository<Movie, String> {

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value =
    """
    INSERT INTO movies (movie_id, title, poster_url)
    VALUES (:movieId, :title, :posterUrl) 
    ON CONFLICT (movie_id) DO NOTHING
    """)
    void insertIfAbsent(
            String movieId, String title, String posterUrl
    );
}
