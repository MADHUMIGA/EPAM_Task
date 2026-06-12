package com.epam.campus;

/**
 *  program that uses Optional to check if an input string is null or not
 */
public class App {
    public static void main(String[] args) {

        StringReader stringReader=new StringReader();
        StringPrinter stringPrinter=new StringPrinter();
        CheckNullString checkNullString=new CheckNullString();

        System.out.println("Enter a String: ");
        String checkedString = checkNullString.getSafeString(stringReader.readString());
        stringPrinter.print(checkedString);

    }
}
