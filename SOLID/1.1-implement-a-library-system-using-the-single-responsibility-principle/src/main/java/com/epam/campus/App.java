package com.epam.campus;

/**
 * Implemented a Library System using the Single Responsibility Principle
 */
public class App {
    public static void main(String[] args) {

        System.out.println("<<Library Management>>");

        BookManager bookManager=new BookManager();
        UserManager userManager=new UserManager();

        System.out.println("Adding user...");
        userManager.registerUser("Madhu");
        userManager.registerUser("Malu");

        System.out.println("Adding Books...");
        bookManager.addBook("Psychology of Money");
        bookManager.addBook("Who will cry when you die");
        bookManager.addBook("5 AM Club");

        System.out.println("Removing Book...");
        bookManager.removeBook("Alchemist");

        System.out.println("Searching Book...");
        if(bookManager.searchBook("5 AM Club")){
            System.out.println("Book exist");
        }

        System.out.println("Printing Users");
        Printer.printName(userManager.getAllUsers());
        System.out.println("Printing Books");
        Printer.printName(bookManager.getAllBooks());
    }
}
