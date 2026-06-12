package com.epam.campus;

import java.util.*;
import java.util.function.Predicate;

public class StringService {
    // Predicate functional interface
    private static final Predicate<String> LENGTH_GREATER_THAN_5 =
            s -> s.length() > 5;

    public boolean hasStringLengthGreaterThanFive(List<String> list) {
        return list.stream().anyMatch(LENGTH_GREATER_THAN_5);
    }
}
