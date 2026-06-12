package com.epam.campus;

import java.util.function.Function;
import java.util.*;

public class UpperCaseConvertor {

    //function object
    Function<String,String> function= String::toUpperCase; // same as (s)->s.toUpperCase()

    /**
     * transforms lower to upper case
     * @param input list
     * @return transformed string
     */
    public List<String> transformStrings(List<String> input){
       return input.stream().map(function).toList();

    }
}
