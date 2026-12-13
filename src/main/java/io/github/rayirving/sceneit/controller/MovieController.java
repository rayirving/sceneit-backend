package io.github.rayirving.sceneit.controller;

import io.github.rayirving.sceneit.dto.response.MovieDetailResponse;
import io.github.rayirving.sceneit.dto.response.MovieSummaryResponse;
import io.github.rayirving.sceneit.service.MovieService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public List<MovieSummaryResponse> searchMovies(@RequestParam("search") String title) {
        return movieService.searchMovies(title);
    }

    @GetMapping("/{imdbId}")
    public MovieDetailResponse getMovie(@PathVariable("imdbId") String imdbId) {
        return movieService.getMovie(imdbId);
    }
}
