package com.epam.campus;

import java.util.Scanner;

/**
 * Creates a list of Movie objects with attributes like title, release year, and rating.
 * Implement Comparable to sort the movies by rating in ascending order.
 */
public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MovieReader reader = new MovieReader(sc);
        MovieService service = new MovieService();

        System.out.print("How many movies do you want to add? ");
        int count;
        while (true) {
            try {
                count = Integer.parseInt(sc.nextLine());
                if (count <= 0) throw new IllegalArgumentException();
                break;
            } catch (Exception e) {
                System.out.println("Enter a valid positive number:");
            }
        }

        for (int i = 0; i < count; i++) {
            System.out.println("\nMovie #" + (i + 1));
            Movie movie = reader.readMovie();
            service.addMovie(movie);
        }

        service.printMoviesSortedByRating();
    }

}
