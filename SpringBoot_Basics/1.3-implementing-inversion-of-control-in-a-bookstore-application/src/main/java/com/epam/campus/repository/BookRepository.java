package com.epam.campus.repository;

import com.epam.campus.model.Book;

import java.util.List;

public interface BookRepository {
    public List<Book> findAllBooks();
}
