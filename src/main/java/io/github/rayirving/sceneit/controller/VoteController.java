package io.github.rayirving.sceneit.controller;

import io.github.rayirving.sceneit.dto.request.VoteRequest;
import io.github.rayirving.sceneit.service.VoteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/reviews/{reviewId}/vote")
public class VoteController {

    private final VoteService voteService;

    public VoteController(VoteService voteService) {
        this.voteService = voteService;
    }

    @PutMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void castVote(
            @PathVariable UUID reviewId,
            @RequestHeader("test-uid") String firebaseUid,
            @Valid @RequestBody VoteRequest request
    ) {
        voteService.castVote(reviewId, firebaseUid, request);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeVote(
            @PathVariable UUID reviewId,
            @RequestHeader("test-uid") String firebaseUid
    ) {
        voteService.removeVote(reviewId, firebaseUid);
    }
}
