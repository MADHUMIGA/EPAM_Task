package com.epam.campus;

import java.util.List;

/**
 * Transform Strings to Uppercase Using Function
 */
public class App {
    public static void main(String[] args) {


        StringReader stringReader=new StringReader();
        StringService stringService=new StringService();
        StringPrinter stringPrinter=new StringPrinter();
        UpperCaseConvertor upperCaseConvertor=new UpperCaseConvertor();

        //input logic
        int count = stringReader.readStringCount();
        for(int i=0;i<count;i++) {
            stringService.addString(stringReader.readString());
        }

        //output logic
        System.out.println("Transformed Strings to Uppercase ");
        List<String> transformedStrings = upperCaseConvertor.transformStrings(stringService.getStrings());
        stringPrinter.printStrings(transformedStrings );

    }
}
