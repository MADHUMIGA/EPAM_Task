package com.epam.campus;

import java.util.List;

public class FlatListService {

    /**
     *  Flattens a list of lists
     * @param nested list of list
     * @return flatten list
     */
    public List<Integer> flattenNestedList(List<List<Integer>> nested) {
       return  nested.stream().flatMap(List::stream).toList();
    }
}
