package com.epam.campus.service;

import com.epam.campus.model.Book;
import com.epam.campus.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer handling bookstore business logic.
 */
@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> getAvailableBooks() {

        List<Book> books = bookRepository.findAllBooks();

        if (books.isEmpty()) {
            throw new IllegalStateException("Book inventory is empty.");
        }

        return books;
    }

    @Override
    public boolean isBookAvailable(String name) {
        return bookRepository.findAllBooks()
                .stream()
                .anyMatch(book -> book.getName().equalsIgnoreCase(name));
    }
}