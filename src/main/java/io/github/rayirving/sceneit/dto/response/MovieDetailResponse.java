package io.github.rayirving.sceneit.dto.response;

import java.time.LocalDate;
import java.util.List;

public record MovieDetailResponse(
        String movieId, String title,
        String synopsis,
        String ageRating,
        LocalDate releaseDate,
        Short runtimeMinutes,
        String posterUrl,
        List<String> genres,
        List<String> directors,
        List<String> writers,
        List<String> actors,
        Double averageRating,
        long reviewCount
) {
}
