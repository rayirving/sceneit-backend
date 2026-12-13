package io.github.rayirving.sceneit.service;

import io.github.rayirving.sceneit.dto.request.VoteRequest;
import io.github.rayirving.sceneit.entity.Review;
import io.github.rayirving.sceneit.entity.User;
import io.github.rayirving.sceneit.entity.Vote;
import io.github.rayirving.sceneit.entity.VoteId;
import io.github.rayirving.sceneit.exception.NotFoundException;
import io.github.rayirving.sceneit.repository.ReviewRepository;
import io.github.rayirving.sceneit.repository.VoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class VoteService {
    private final VoteRepository voteRepository;
    private final ReviewRepository reviewRepository;
    private final UserService userService;

    public VoteService(
            VoteRepository voteRepository,
            ReviewRepository reviewRepository,
            UserService userService) {
        this.voteRepository = voteRepository;
        this.reviewRepository = reviewRepository;
        this.userService = userService;
    }

    @Transactional
    public void castVote(UUID reviewId, String firebaseUid, VoteRequest request) {
        User user = userService.getCurrentUser(firebaseUid);
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new NotFoundException("Review not found"));

        VoteId voteId = new VoteId(user.getUserId(), reviewId);
        Vote existing = voteRepository.findById(voteId).orElse(null);

        if (existing != null) {
            existing.setType(request.type());
        } else {
            voteRepository.save(new Vote(user, review, request.type()));
        }
    }

    @Transactional
    public void removeVote(UUID reviewId, String firebaseUid) {
        User user = userService.getCurrentUser(firebaseUid);
        voteRepository.deleteById(new VoteId(user.getUserId(), reviewId));
    }
}