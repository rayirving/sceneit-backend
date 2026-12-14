package io.github.rayirving.sceneit.controller;

import io.github.rayirving.sceneit.dto.request.CreateReviewRequest;
import io.github.rayirving.sceneit.dto.response.ReviewResponse;
import io.github.rayirving.sceneit.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping("/movies/{imdbId}/reviews")
    public List<ReviewResponse> getReviews(@PathVariable String imdbId) {
        return reviewService.getReviewsForMovie(imdbId);
    }

    @GetMapping("/reviews")
    public List<ReviewResponse> getRecentReviews() {
        return reviewService.getRecentReviews();
    }

    @PostMapping("/movies/{imdbId}/reviews")
    @ResponseStatus(HttpStatus.CREATED)
    public ReviewResponse createReview(
            @PathVariable String imdbId,
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody CreateReviewRequest request
    ) {
        return reviewService.create(imdbId, jwt.getSubject(), request);
    }

    @DeleteMapping("/reviews/{reviewId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReview(
            @PathVariable UUID reviewId,
            @AuthenticationPrincipal Jwt jwt
    ) {
        reviewService.delete(reviewId, jwt.getSubject());
    }

    @GetMapping("/users/{userId}/reviews")
    public List<ReviewResponse> getReviewsByUser(@PathVariable UUID userId) {
        return reviewService.getReviewsByUser(userId);
    }
}
