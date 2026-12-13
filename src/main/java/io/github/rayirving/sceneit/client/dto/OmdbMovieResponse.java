package io.github.rayirving.sceneit.client.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record OmdbMovieResponse(
        @JsonProperty("imdbID") String imdbId,
        @JsonProperty("Title") String title,
        @JsonProperty("Plot") String plot,
        @JsonProperty("Rated") String rated,
        @JsonProperty("Released") String released,
        @JsonProperty("Runtime") String runtime,
        @JsonProperty("Genre") String genre,
        @JsonProperty("Director") String director,
        @JsonProperty("Writer") String writer,
        @JsonProperty("Actors") String actors,
        @JsonProperty("Poster") String poster,
        @JsonProperty("Response") String response,
        @JsonProperty("Error") String error
) {
}
