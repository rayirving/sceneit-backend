package io.github.rayirving.sceneit.service;

import io.github.rayirving.sceneit.client.OmdbClient;
import io.github.rayirving.sceneit.client.OmdbMapper;
import io.github.rayirving.sceneit.client.dto.OmdbMovieResponse;
import io.github.rayirving.sceneit.client.dto.OmdbSearchItem;
import io.github.rayirving.sceneit.client.dto.OmdbSearchResponse;
import io.github.rayirving.sceneit.dto.response.MovieDetailResponse;
import io.github.rayirving.sceneit.dto.response.MovieSummaryResponse;
import io.github.rayirving.sceneit.entity.Movie;
import io.github.rayirving.sceneit.repository.MovieRepository;
import io.github.rayirving.sceneit.repository.ReviewRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
public class MovieService {
    private final MovieRepository movieRepository;
    private final ReviewRepository reviewRepository;
    private final OmdbClient omdbClient;
    private final OmdbMapper omdbMapper;

    public MovieService(
            MovieRepository movieRepository,
            ReviewRepository reviewRepository,
            OmdbClient omdbClient,
            OmdbMapper omdbMapper
    ) {
        this.movieRepository = movieRepository;
        this.reviewRepository = reviewRepository;
        this.omdbClient = omdbClient;
        this.omdbMapper = omdbMapper;
    }

    public List<MovieSummaryResponse> searchMovies(String title) {
        OmdbSearchResponse response = omdbClient.search(title, 1);
        if (response.search() == null) {
            return List.of();
        }
        else {
            List<MovieSummaryResponse> results = new ArrayList<>();

            for (OmdbSearchItem item : response.search()) {
                String poster = omdbMapper.changeNAToNull(item.poster());

                movieRepository.insertIfAbsent(item.imdbId(), item.title(), poster);

                results.add(new MovieSummaryResponse(
                        item.imdbId(),
                        item.title(),
                        item.year(),
                        poster
                ));
            }
            return results;
        }


    }

    @Transactional
    public MovieDetailResponse getMovie(String imdbId) {
        Movie movie = loadMovie(imdbId);
        Double averageRating = reviewRepository.averageRatingForMovie(imdbId);
        long reviewCount = reviewRepository.countByMovie_MovieId(imdbId);

        return new MovieDetailResponse(
                movie.getMovieId(),
                movie.getTitle(),
                movie.getSynopsis(),
                movie.getAgeRating(),
                movie.getReleaseDate(),
                movie.getRuntimeMinutes(),
                movie.getPosterUrl(),
                movie.getGenres(),
                movie.getDirectors(),
                movie.getWriters(),
                movie.getActors(),
                averageRating,
                reviewCount
        );
    }

    @Transactional
    public Movie loadMovie(String imdbId) {
        Movie movie = movieRepository.findById(imdbId).orElse(null);
        if (movie != null && movie.getDetailsFetchedAt() != null) {
            return movie;
        } else {
            OmdbMovieResponse response = omdbClient.getById(imdbId);
            if (movie == null) {
                movie = new Movie(response.imdbId(), response.title());
            }
            omdbMapper.fillDetails(movie, response);
            movie.setDetailsFetchedAt(Instant.now());

            return movieRepository.save(movie);
        }
    }
}
