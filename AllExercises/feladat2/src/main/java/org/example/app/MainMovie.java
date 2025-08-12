package org.example.app;

import org.example.streams.Movie;
import org.example.streams.MovieListProvider;
import org.example.streams.MovieService;
import org.example.streams.MovieServiceImpl;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.Map;

public class MainMovie {


    public static void main(String[] args) {

        List<Movie> movies = MovieListProvider.getMovie();


        MovieService movieService = new MovieServiceImpl(movies);


        System.out.println("Movies with rating higher than 9.0");
        Set<Movie> highRated = movieService.getMoviesWithRatingHigherThen(9.0);
        highRated.forEach(System.out::println);


        System.out.println("\nMovies released after 2000");
        movieService.printMoviesReleasedAfterYear(2000);


        System.out.println("\nAverage movie rating");
        System.out.println(movieService.getAverageRating());


        System.out.println("\nMovies grouped by genre");
        Map<String, List<Movie>> grouped = movieService.groupMoviesByGenre();
        grouped.forEach((genre, movieList) -> {
            System.out.println("Genre: " + genre);
            movieList.forEach(System.out::println);
        });


        System.out.println("\nNumber of 'Drama' movies");
        System.out.println(movieService.countMoviesFromGenre("Drama"));


        System.out.println("\nMovies ordered by release date");
        movieService.printMovieListOrderedByReleaseDate();


        System.out.println("\nSearch for movie with title 'The Godfather'");
        Optional<Movie> searched = movieService.getMovieWithTitle("The Godfather");
        if (searched.isPresent()) {
            System.out.println(searched.get());
        } else {
            System.out.println("Movie with title 'The Godfather' was not found.");
        }


        System.out.println("\nAvailable genres");
        List<String> genres = movieService.getGenres();
        genres.forEach(System.out::println);
    }
}


