package com.epam.campus;


import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    public List<Book> getOverdueBooks() {
        // Uses CURRENT_DATE JPQL function
        return bookRepository.findOverdueBooksCurrentDate();
    }

    public List<Book> getOverdueBooks(LocalDate today) {
        // Uses parameterized JPQL query
        return bookRepository.findOverdueBooks(today);
    }
}