package com.epam.campus;
import java.util.Scanner;

public class MovieReader {
    private final Scanner sc;

    public MovieReader(Scanner sc) {
        this.sc = sc;
    }

    /**
     * reads movie properties
     * @return movie object
     */
    public Movie readMovie() {
        String title;
        while (true) {
            try {
                System.out.print("Enter movie title: ");
                title = MovieValidator.validateTitle(sc.nextLine());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        int year;
        while (true) {
            try {
                System.out.print("Enter release year: ");
                year = MovieValidator.validateYear(Integer.parseInt(sc.nextLine()));
                break;
            } catch (Exception e) {
                System.out.println("Invalid year. Try again.");
            }
        }

        double rating;
        while (true) {
            try {
                System.out.print("Enter rating (0-10): ");
                rating = MovieValidator.validateRating(Double.parseDouble(sc.nextLine()));
                break;
            } catch (Exception e) {
                System.out.println("Invalid rating. Try again.");
            }
        }

        return new Movie(title, year, rating);
    }
}
