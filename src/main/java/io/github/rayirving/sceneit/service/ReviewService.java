package io.github.rayirving.sceneit.service;

import io.github.rayirving.sceneit.dto.request.CreateReviewRequest;
import io.github.rayirving.sceneit.dto.response.ReviewResponse;
import io.github.rayirving.sceneit.entity.Movie;
import io.github.rayirving.sceneit.entity.Review;
import io.github.rayirving.sceneit.entity.User;
import io.github.rayirving.sceneit.exception.ForbiddenException;
import io.github.rayirving.sceneit.exception.NotFoundException;
import io.github.rayirving.sceneit.repository.ReviewRepository;
import io.github.rayirving.sceneit.repository.VoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final VoteRepository voteRepository;
    private final MovieService movieService;
    private final UserService userService;

    public ReviewService(
            ReviewRepository reviewRepository,
            VoteRepository voteRepository,
            MovieService movieService,
            UserService userService
            ) {
        this.reviewRepository = reviewRepository;
        this.voteRepository = voteRepository;
        this.movieService = movieService;
        this.userService = userService;
    }

    @Transactional(readOnly = true)
    public List<ReviewResponse> getReviewsForMovie(String imdbId) {
        List<ReviewResponse> results = new ArrayList<>();
        for (Review review : reviewRepository.findByMovie_MovieIdOrderByCreatedAtDesc(imdbId)) {
            results.add(toResponse(review));
        }
        return results;
    }

    @Transactional
    public ReviewResponse create(String imdbId, String firebaseUid, CreateReviewRequest request) {
        User user = userService.getCurrentUser(firebaseUid);
        Movie movie = movieService.loadMovie(imdbId);

        Review review = new Review(movie, user, request.content(), request.rating());
        return toResponse(reviewRepository.save(review));
    }

    @Transactional
    public void delete(UUID reviewId, String firebaseUid) {
        User user = userService.getCurrentUser(firebaseUid);
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new NotFoundException("Review not found"));

        if (!review.getUser().getUserId().equals(user.getUserId())) {
            throw new ForbiddenException("You can only delete your own reviews");
        }
        reviewRepository.delete(review);
    }

    @Transactional(readOnly = true)
    public List<ReviewResponse> getReviewsByUser(UUID userId) {
        List<ReviewResponse> results = new ArrayList<>();
        for (Review review : reviewRepository.findByUser_UserIdOrderByCreatedAtDesc(userId)) {
            results.add(toResponse(review));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public List<ReviewResponse> getRecentReviews() {
        List<ReviewResponse> results = new ArrayList<>();
        for (Review review : reviewRepository.findTop20ByOrderByCreatedAtDesc()) {
            results.add(toResponse(review));
        }
        return results;
    }

    private ReviewResponse toResponse(Review review) {
        long likes = voteRepository.countByReview_ReviewIdAndType(review.getReviewId(), "L");
        long dislikes = voteRepository.countByReview_ReviewIdAndType(review.getReviewId(), "DL");

        return new ReviewResponse(
                review.getReviewId(),
                review.getMovie().getMovieId(),
                review.getMovie().getTitle(),
                review.getMovie().getPosterUrl(),
                review.getUser().getUserId(),
                review.getUser().getUsername(),
                review.getRating(),
                review.getContent(),
                review.getCreatedAt(),
                likes,
                dislikes
        );
    }
}