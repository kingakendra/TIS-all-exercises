package org.example.streams;

import java.util.List;
import java.util.*;
import java.util.stream.Collectors;


public class MovieServiceImpl implements MovieService {


    private final List<Movie> movies;

    public MovieServiceImpl(List<Movie> movies) {
        if (movies == null) {
            this.movies = new ArrayList<>();
        } else {
            this.movies = List.copyOf(movies);
        }

    }

    @Override
    public Set<Movie> getMoviesWithRatingHigherThen(double rating) {
        return movies.stream()
                .filter(m -> m.getRating() > rating)
                .collect(Collectors.toSet());
    }

    @Override
    public void printMoviesReleasedAfterYear(int year) {
        movies.stream()
                .filter(m -> m.getReleaseYear() > year)
                .forEach(System.out::println);
    }

    @Override
    public OptionalDouble getAverageRating() {
        return movies.stream()
                .mapToDouble(Movie::getRating)
                .average();
    }

    @Override
    public Map<String, List<Movie>> groupMoviesByGenre() {
        return movies.stream()
                .collect(Collectors.groupingBy(Movie::getGenre));
    }

    @Override
    public Long countMoviesFromGenre(String genre) {
        return movies.stream()
                .filter(m -> m.getGenre().equalsIgnoreCase(genre))
                .count();
    }

    @Override
    public void printMovieListOrderedByReleaseDate() {
        movies.stream()
                .sorted(Comparator.comparingInt(Movie::getReleaseYear))
                .forEach(System.out::println);
    }

    @Override
    public Optional<Movie> getMovieWithTitle(String title) {
        return movies.stream()
                .filter(m -> m.getTitle().equalsIgnoreCase(title))
                .findFirst();
    }

    @Override
    public List<String> getGenres() {
        return movies.stream()
                .map(Movie::getGenre)
                .distinct()
                .collect(Collectors.toList());
    }
}

