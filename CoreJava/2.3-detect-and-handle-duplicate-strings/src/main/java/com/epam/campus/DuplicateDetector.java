package com.epam.campus;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Implementation of IDuplicateDetector for detecting duplicate strings.
 */
public class DuplicateDetector implements IDuplicateDetector {

    /**
     * Detects duplicates from a list of string items.
     * @param items list of strings which may contain duplicates or null
     * @return a set of duplicate values (in insertion order). Empty set if none or if input is null/empty.
     */
    @Override
    public Set<String> findDuplicates(List<String> items) {


        Set<String> duplicates = new LinkedHashSet<>();

        if (items == null || items.isEmpty()) {
            return duplicates;
        }

        // HashSet uses hashCode() and equals() internally to determine uniqueness
        Set<String> unique = new HashSet<>();

        for (String item : items) {
            // add returns false if item (based on equals/hashCode) is already present
            boolean added = unique.add(item);
            if (!added) {
                duplicates.add(item);
            }
        }

        return duplicates;
    }
}