package io.github.rayirving.sceneit.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "reviews")
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID reviewId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id")
    private Movie movie;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    private String content;
    private Short rating;

    private Instant createdAt;

    protected Review() {
    }

    public Review(Movie movie, User user, String content, Short rating) {
        this.movie = movie;
        this.user = user;
        this.content = content;
        this.rating = rating;
        this.createdAt = Instant.now();
    }

    public UUID getReviewId() {
        return reviewId;
    }

    public Movie getMovie() {
        return movie;
    }

    public User getUser() {
        return user;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Short getRating() {
        return rating;
    }

    public void setRating(Short rating) {
        this.rating = rating;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

}
