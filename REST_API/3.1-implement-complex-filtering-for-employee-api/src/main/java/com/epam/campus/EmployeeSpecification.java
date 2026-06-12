package com.epam.campus;

import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

public class EmployeeSpecification {

    public static Specification<Employee> filterEmployees(
            String department,
            Double minSalary,
            Double maxSalary) {

        return (root, query, cb) -> {

            Predicate predicate = cb.conjunction();

            if (department != null) {
                predicate = cb.and(predicate,
                        cb.equal(root.get("department"), department));
            }

            if (minSalary != null) {
                predicate = cb.and(predicate,
                        cb.greaterThanOrEqualTo(root.get("salary"), minSalary));
            }

            if (maxSalary != null) {
                predicate = cb.and(predicate,
                        cb.lessThanOrEqualTo(root.get("salary"), maxSalary));
            }

            return predicate;
        };
    }
}