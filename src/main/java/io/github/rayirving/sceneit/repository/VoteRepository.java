package io.github.rayirving.sceneit.repository;

import io.github.rayirving.sceneit.entity.Vote;
import io.github.rayirving.sceneit.entity.VoteId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface VoteRepository extends JpaRepository<Vote, VoteId> {

    long countByReview_ReviewIdAndType(UUID reviewId, String type);
}
