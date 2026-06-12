package com.epam.campus.repository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.util.*;
/**
 * Repository class responsible for retrieving coffee types
 * from application configuration.
 */
@Repository
public class CoffeeRepository {

    private final List<String> coffees;

    public CoffeeRepository(@Value("${coffee.types}") String coffeeTypes) {

        if (coffeeTypes == null ||
                coffeeTypes.isBlank() ||
                coffeeTypes.equalsIgnoreCase("null")) {

            this.coffees = List.of();
        } else {
            this.coffees = Arrays.stream(coffeeTypes.split(","))
                    .map(String::trim)
                    .filter(s -> !s.isBlank())
                    .toList();
        }
    }

    public List<String> getAvailableCoffees() {
        return coffees;
    }
}
