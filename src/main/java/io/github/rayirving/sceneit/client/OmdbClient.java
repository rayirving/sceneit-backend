package io.github.rayirving.sceneit.client;

import io.github.rayirving.sceneit.client.dto.OmdbMovieResponse;
import io.github.rayirving.sceneit.client.dto.OmdbSearchResponse;
import io.github.rayirving.sceneit.exception.NotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class OmdbClient {
    private final RestClient restClient;

    private final String apiKey;

    public OmdbClient(RestClient restClient, @Value("${omdb.api-key}") String apiKey) {
        this.restClient = restClient;
        this.apiKey = apiKey;
    }

    public OmdbMovieResponse getById(String imdbId) {
        OmdbMovieResponse result = restClient.get()
                .uri(
                        uriBuilder -> uriBuilder
                                .queryParam("apikey", apiKey)
                                .queryParam("i", imdbId)
                                .build())
                .retrieve()
                .body(OmdbMovieResponse.class);

        if ("False".equals(result.response())) {
            throw new NotFoundException("Movie not found: " + result.error());
        }
        return result;

    }

    public OmdbSearchResponse search(String query, int page) {
        OmdbSearchResponse result = restClient.get()
                .uri(
                        uriBuilder -> uriBuilder
                                .queryParam("apikey", apiKey)
                                .queryParam("s", query)
                                .queryParam("page", page)
                                .build())
                .retrieve()
                .body(OmdbSearchResponse.class);

        if ("False".equals(result.response())
                && !"Movie not found!".equals(result.error())) {
            throw new IllegalStateException("OMDb error: " + result.error());
        }
        return result;
    }

}
