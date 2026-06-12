package com.epam.campus;

import java.util.function.Predicate;

public class IntegerPredicateFactory {

    public static final Predicate<Integer> GREATER_THAN_10= (n)->n>10;

    public static final Predicate<Integer> DIVISIBLE_BY_3= (n)->n%3==0;

    /**
     * combines two predicate
     * @return chaining predicate
     */
    public static Predicate<Integer> getPredicate(){

        return GREATER_THAN_10.and(DIVISIBLE_BY_3);
    }
}
