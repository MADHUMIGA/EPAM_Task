package com.epam.campus;

import java.util.List;
import java.util.function.Consumer;

public class StringPrinter {

    /**
     * prints string and length
     * @param list string list
     */
    public void printStrings(List<String> list, Consumer<String> consumer){
        list.forEach(consumer);
    }
}
