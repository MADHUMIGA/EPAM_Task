package com.epam.campus;

    public class Movie implements Comparable<Movie> {

        private final String title;
        private final int releaseYear;
        private final double rating;

        public Movie(String title, int releaseYear, double rating) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be empty");
            }
            if (releaseYear <= 1800 || releaseYear > 2100) {
                throw new IllegalArgumentException("Release year must be realistic");
            }
            if (rating < 0 || rating > 10) {
                throw new IllegalArgumentException("Rating must be between 0 and 10");
            }
            this.title = title.trim();
            this.releaseYear = releaseYear;
            this.rating = rating;
        }

        public String getTitle() { return title; }
        public int getReleaseYear() { return releaseYear; }
        public double getRating() { return rating; }

        @Override
        public int compareTo(Movie other) {
            return Double.compare(this.rating, other.rating); // ascending order
        }

        @Override
        public String toString() {
            return String.format("%s (%d) - Rating: %.1f", title, releaseYear, rating);
        }
    }

