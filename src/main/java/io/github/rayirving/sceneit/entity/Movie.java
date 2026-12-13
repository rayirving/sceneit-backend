package io.github.rayirving.sceneit.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "movies")
public class Movie {

    // Primary Key
    @Id
    private String movieId;

    private String title;
    private String synopsis;
    private String ageRating;
    private LocalDate releaseDate;
    private Short runtimeMinutes;
    private String posterUrl;

    private List<String> genres;
    private List<String> directors;
    private List<String> writers;
    private List<String> actors;

    @CreationTimestamp
    private Instant fetchedAt;
    private Instant detailsFetchedAt;


    // Constructors
    protected Movie() {
    }

    public Movie(
            String movieId,
            String title
    ) {
        this.movieId = movieId;
        this.title = title;
    }

    // Getters and Setters
    public String getMovieId() {
        return movieId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSynopsis() {
        return synopsis;
    }

    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }

    public String getAgeRating() {
        return ageRating;
    }

    public void setAgeRating(String ageRating) {
        this.ageRating = ageRating;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public Short getRuntimeMinutes() {
        return runtimeMinutes;
    }

    public void setRuntimeMinutes(Short runtimeMinutes) {
        this.runtimeMinutes = runtimeMinutes;
    }

    public String getPosterUrl() {
        return posterUrl;
    }

    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
    }

    public List<String> getGenres() {
        return genres;
    }

    public void setGenres(List<String> genres) {
        this.genres = genres;
    }

    public List<String> getDirectors() {
        return directors;
    }

    public void setDirectors(List<String> directors) {
        this.directors = directors;
    }

    public List<String> getWriters() {
        return writers;
    }

    public void setWriters(List<String> writers) {
        this.writers = writers;
    }

    public List<String> getActors() {
        return actors;
    }

    public void setActors(List<String> actors) {
        this.actors = actors;
    }

    public Instant getFetchedAt() {
        return fetchedAt;
    }

    public Instant getDetailsFetchedAt() {
        return detailsFetchedAt;
    }

    public void setDetailsFetchedAt(Instant detailsFetchedAt) {
        this.detailsFetchedAt = detailsFetchedAt;
    }
}
