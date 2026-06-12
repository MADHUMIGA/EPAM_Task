package com.epam.campus;


import java.util.*;

public class MovieService {
    private final List<Movie> movies = new ArrayList<>();

    /**
     * adds movie to list
     * @param movie object
     */
    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    /**
     * return list for printing
     * @return unmodifiable
     */
    public List<Movie> getMovies() {
        return Collections.unmodifiableList(movies);
    }

    /**
     * prints the sorted list of movie by rating
     */
    public void printMoviesSortedByRating() {
        List<Movie> sorted = new ArrayList<>(movies);
        Collections.sort(sorted);
        System.out.println("\nMovies sorted by rating (ascending):");
        sorted.forEach(System.out::println);
    }
}
