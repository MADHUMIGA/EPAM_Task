package com.epam.campus;

import java.util.*;

public class BookService {
    private final Set<Book> books=new LinkedHashSet<>();

    /**
     * adds book to set
     * @param book new object
     */
    void addBook(Book book){
        books.add(book);
    }

    /**
     * iterates and print unique book name
     */
    void getBook(){
        System.out.println("Books in insertion order:");
        int i = 1;
        for(Book book: books){
            System.out.println("Book "+i++ +" "+book.getName());
        }
    }
}
