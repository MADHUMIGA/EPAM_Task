package com.epam.campus;

/**
 * Demonstrates the immutability of the String class
 * by performing concatenation
 */
public class stringConcatenation {

    public static void main(String[] args){

    //Original String does not change  on concatenation
    String webUrl= "https://telescope.epam.com";
    String endAPI= "/profile";
    System.out.println("Before concat, webUrl: "+webUrl+" HashCode: "+System.identityHashCode(webUrl));
    String newUrl= webUrl.concat(endAPI);
    System.out.println("After concat, webUrl: "+webUrl+" HashCode: "+System.identityHashCode(webUrl));

    //String Manipulation creates new String object
    webUrl=newUrl;
    System.out.println("New Object Created, webUrl: "+webUrl+" HashCode: "+System.identityHashCode(webUrl));



    }
}
