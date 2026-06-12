package com.epam.campus;

/**
 * Demonstrate that the insertion order is maintained.
 */
public class App {
    public static void main(String[] args) {

        InputReader inputReader=new InputReader();
        BookService bookService =new BookService();

        //input logic
        int count = inputReader.readBookCount();
        for(int i=0;i<count;i++){
            bookService.addBook(inputReader.readBook());
        }

        //output logic
        bookService.getBook();
    }
}
