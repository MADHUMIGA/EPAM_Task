package com.epam.campus;

import java.util.List;
import java.util.function.Consumer;

/**
 *  program that chains two Consumer functional interfaces to print a list of strings and their lengths.
 */
public class App {
    public static void main(String[] args) {


        StringReader stringReader=new StringReader();
        StringService stringService=new StringService();
        StringPrinter stringPrinter=new StringPrinter();
        StringConsumerFactory stringConsumerFactory=new StringConsumerFactory();

        //input logic
        int count = stringReader.readStringCount();
        for(int i=0;i<count;i++) {
            stringService.addString(stringReader.readString());
        }

        //output logic
        System.out.println("chaining consumer to print Strings name and length ");
        List<String> list= stringService.getStrings();
        Consumer<String> chainingConsumer = stringConsumerFactory.getConsumer();
        stringPrinter.printStrings(list,chainingConsumer );

    }
}
