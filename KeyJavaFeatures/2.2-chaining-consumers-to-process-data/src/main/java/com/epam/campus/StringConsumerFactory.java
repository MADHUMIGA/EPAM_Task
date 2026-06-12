package com.epam.campus;

import java.util.function.Consumer;

public class StringConsumerFactory {

    public static final Consumer<String> STRING_LENGTH= (s)->System.out.println(s.length());

    public static final Consumer<String> PRINT_STRING= System.out::println;

    /**
     * combines two consumer
     * @return chaining consumer
     */
    Consumer<String> getConsumer(){
        return PRINT_STRING.andThen(STRING_LENGTH);
    }
}
