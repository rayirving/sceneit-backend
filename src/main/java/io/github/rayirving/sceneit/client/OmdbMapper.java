package io.github.rayirving.sceneit.client;

import io.github.rayirving.sceneit.client.dto.OmdbMovieResponse;
import io.github.rayirving.sceneit.entity.Movie;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@Component
public class OmdbMapper {


    public void fillDetails(Movie movie, OmdbMovieResponse response) {
        movie.setTitle(response.title());
        movie.setSynopsis(changeNAToNull(response.plot()));
        movie.setAgeRating(changeNAToNull(response.rated()));
        movie.setReleaseDate(parseReleased(response.released()));
        movie.setRuntimeMinutes(parseRuntime(response.runtime()));
        movie.setPosterUrl(changeNAToNull(response.poster()));
        movie.setGenres(splitList(response.genre()));
        movie.setDirectors(splitList(response.director()));
        movie.setWriters(splitList(response.writer()));
        movie.setActors(splitList(response.actors()));

    }

    private String changeNAToNull(String value) {
        if (value == null) { return null;}
        if (value.isBlank()) { return null;}
        if (value.equals("N/A")) { return null;}
        else return value;
    }

    private Short parseRuntime(String value) {
        if (changeNAToNull(value) == null) { return null;}
        else {
            try {
                return Short.parseShort(value.split(" ")[0]);
            }
            catch (Exception e) {
                return null;
            }

        }
    }

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);

    private LocalDate parseReleased(String value) {
        if (changeNAToNull(value) == null) { return null;}
        else {
            try {
                return LocalDate.parse(value, formatter);
            }
            catch (Exception e) {
                return null;
            }

        }
    }

    private List<String> splitList(String value) {
        if (changeNAToNull(value) == null) { return null;}

        String[] list = value.split(",");

        for (int i = 0; i < list.length; i++) {
            list[i] = list[i].trim();
        }

        return Arrays.asList(list);
    }
}

