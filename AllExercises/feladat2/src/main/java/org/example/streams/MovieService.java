package org.example.streams;


//import com.exercise.streams.model.Movie;
import java.util.*;

public interface MovieService {

    Set<Movie> getMoviesWithRatingHigherThen(double rating);
    void printMoviesReleasedAfterYear(int year);
    OptionalDouble getAverageRating();
    Map<String, List<Movie>> groupMoviesByGenre();
    Long countMoviesFromGenre(String genre);
    void printMovieListOrderedByReleaseDate();
    Optional<Movie> getMovieWithTitle(String title);
    List<String> getGenres();//Get all genres only once
}

