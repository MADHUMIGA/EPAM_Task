package com.epam.campus;


import java.util.List;

public interface IBookManager {
        void addBook(String book);
        void removeBook(String book);
        boolean searchBook(String book);
        List<String> getAllBooks();
    }
