package io.github.rayirving.sceneit.controller;

import io.github.rayirving.sceneit.dto.request.VoteRequest;
import io.github.rayirving.sceneit.service.VoteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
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
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody VoteRequest request
    ) {
        voteService.castVote(reviewId, jwt.getSubject(), request);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeVote(
            @PathVariable UUID reviewId,
            @AuthenticationPrincipal Jwt jwt
    ) {
        voteService.removeVote(reviewId, jwt.getSubject());
    }
}
