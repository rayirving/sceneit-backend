package io.github.rayirving.sceneit.controller;

import io.github.rayirving.sceneit.dto.request.CreateReviewRequest;
import io.github.rayirving.sceneit.dto.response.ReviewResponse;
import io.github.rayirving.sceneit.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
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

    @PostMapping("/movies/{imdbId}/reviews")
    @ResponseStatus(HttpStatus.CREATED)
    public ReviewResponse createReview(
            @PathVariable String imdbId,
            @RequestHeader("test-uid") String firebaseUid,
            @Valid @RequestBody CreateReviewRequest request
    ) {
        return reviewService.create(imdbId, firebaseUid, request);
    }

    @DeleteMapping("/reviews/{reviewId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReview(
            @PathVariable UUID reviewId,
            @RequestHeader("test-uid") String firebaseUid
    ) {
        reviewService.delete(reviewId, firebaseUid);
    }

    @GetMapping("/users/{userId}/reviews")
    public List<ReviewResponse> getReviewsByUser(@PathVariable UUID userId) {
        return reviewService.getReviewsByUser(userId);
    }
}
