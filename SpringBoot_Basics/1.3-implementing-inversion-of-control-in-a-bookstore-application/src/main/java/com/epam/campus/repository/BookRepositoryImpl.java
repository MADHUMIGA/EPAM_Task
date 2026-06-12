package com.epam.campus.repository;

import com.epam.campus.model.Book;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Repository class to retrieve the book data
 */
@Repository
public class BookRepositoryImpl implements BookRepository{

    private final List<Book> books;

    public BookRepositoryImpl(@Value("${book.names:}") String bookNames) {

        if (bookNames.isBlank()) {
            this.books = List.of();
        } else {
            this.books = Arrays.stream(bookNames.split(","))
                    .map(String::trim)
                    .filter(name -> !name.isBlank())
                    .map(Book::new)
                    .toList();
        }
    }

    @Override
    public List<Book> findAllBooks() {
        return books;
    }
}
