package io.github.rayirving.sceneit.dto.response;

import java.time.Instant;
import java.util.UUID;

public record ReviewResponse(
        UUID reviewId,
        String movieId,
        String movieTitle,
        String posterUrl,
        UUID userId,
        String username,
        Short rating,
        String content,
        Instant createdAt,
        long likes,
        long dislikes
) {
}
