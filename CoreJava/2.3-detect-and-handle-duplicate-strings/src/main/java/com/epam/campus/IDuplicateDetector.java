package com.epam.campus;

import java.util.List;
import java.util.Set;

/**
 * Interface defining operations for detecting duplicate strings.
 */
public interface IDuplicateDetector {

    /**
     * @param items list of string items (may contain null)
     * @return a set containing all duplicate values (contains null if null occurs more than once)
     */
    Set<String> findDuplicates(List<String> items);
}
