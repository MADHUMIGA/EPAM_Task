package com.epam.campus;

import java.util.*;

public class CachePrinter {

    public static void print(Map<String, CacheEntry> cache) {
        System.out.println("Cache contents (in insertion order):");
        int i = 1;
        for (Map.Entry<String, CacheEntry> entry : cache.entrySet()) {
            System.out.println(
                    i++ + ". " + entry.getKey() + " -> " + entry.getValue()
            );
        }
    }
}
