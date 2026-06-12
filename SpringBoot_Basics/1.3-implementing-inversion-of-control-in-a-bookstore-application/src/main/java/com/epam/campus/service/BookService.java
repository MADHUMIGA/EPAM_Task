package com.epam.campus.service;

import com.epam.campus.model.Book;

import java.util.List;

/**
 * Service interface containing business operations.
 */
public interface BookService {
    List<Book> getAvailableBooks();
    boolean isBookAvailable(String name);
}