package io.github.rayirving.sceneit.entity;

import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Embeddable
public class VoteId implements Serializable {
    private UUID userId;
    private UUID reviewId;

    protected VoteId() {}
    public VoteId(UUID userId, UUID reviewId) {
        this.userId = userId;
        this.reviewId = reviewId;
    }

    public UUID getReviewId() {
        return reviewId;
    }

    public UUID getUserId() {
        return userId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        VoteId voteId = (VoteId) o;
        return Objects.equals(userId, voteId.userId) && Objects.equals(reviewId, voteId.reviewId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, reviewId);
    }
}
