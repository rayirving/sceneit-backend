package io.github.rayirving.sceneit.dto.response;

public record MovieSummaryResponse(
        String movieId,
        String title,
        String year,
        String posterUrl
) {
}
