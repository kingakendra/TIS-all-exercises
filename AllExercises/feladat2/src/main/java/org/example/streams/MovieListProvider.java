package org.example.streams;

import java.util.List;

    public class MovieListProvider {

        private static final List<Movie> MOVIE_LIST = List.of(
                new Movie("Inception", "Christopher Nolan", 2010, "Sci-Fi", 8.8),
                new Movie("The Godfather", "Francis Ford Coppola", 1972, "Crime", 9.2),
                new Movie("The Dark Knight", "Christopher Nolan", 2008, "Action", 9.0),
                new Movie("Pulp Fiction", "Quentin Tarantino", 1994, "Crime", 8.9),
                new Movie("The Shawshank Redemption", "Frank Darabont", 1994, "Drama", 9.3),
                new Movie("Schindler's List", "Steven Spielberg", 1993, "Biography", 8.9),
                new Movie("The Lord of the Rings: The Return of the King", "Peter Jackson", 2003, "Fantasy", 8.9),
                new Movie("Fight Club", "David Fincher", 1999, "Drama", 8.8),
                new Movie("Forrest Gump", "Robert Zemeckis", 1994, "Drama", 8.8),
                new Movie("Star Wars: Episode V - The Empire Strikes Back", "Irvin Kershner", 1980, "Sci-Fi", 8.7)
        );

        public static List<Movie> getMovie() {
            return MOVIE_LIST;
        }

    }

