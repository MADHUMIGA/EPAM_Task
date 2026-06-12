package com.epam.campus;

import java.util.*;

public class BookManager implements IBookManager{

    private final Set<String> books = new HashSet<>();

    /**
     * adds book to set
     * @param book input book
     */
    @Override
    public void addBook(String book) {
        if (book == null || book.isBlank())
            throw new IllegalArgumentException("Book name cannot be empty");

        if (!books.add(book)) {
            System.out.println(book + " already exists in library");
        } else {
            System.out.println(book + " added to library");
        }
    }

    /**
     * remove book from set
     * @param book input book
     */
    @Override
    public void removeBook(String book) {
        if (!books.remove(book)) {
            System.out.println(book + " not found");
        } else {
            System.out.println(book + " removed");
        }
    }

    /**
     * search if book exist
     * @param book input
     * @return book if exist else print err message
     */
    @Override
    public boolean searchBook(String book) {
        if (books.isEmpty()) {
            System.out.println("No books in library yet");
            return false;
        }
        return books.contains(book);
    }

    /**
     *
     * @return list of books
     */
    @Override
    public List<String> getAllBooks() {
        return new ArrayList<>(books);
    }
}
