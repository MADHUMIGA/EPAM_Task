package com.epam.campus.service;

import com.epam.campus.repository.CoffeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer that provides business logic
 * related to coffee operations.
 */
@Service
public class CoffeeService {

    private final CoffeeRepository coffeeRepository;

    public CoffeeService(CoffeeRepository coffeeRepository) {
        this.coffeeRepository = coffeeRepository;
    }

    public List<String> getAvailableCoffees() {
        List<String> coffees = coffeeRepository.getAvailableCoffees();

        if (coffees == null || coffees.isEmpty()) {
            throw new IllegalStateException("No coffee types available at the moment.");
        }

        return coffees;
    }
}
