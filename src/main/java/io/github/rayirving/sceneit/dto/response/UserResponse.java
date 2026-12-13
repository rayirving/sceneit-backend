package io.github.rayirving.sceneit.dto.response;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(
        UUID userId,
        String username,
        Instant createdAt
) {
}
