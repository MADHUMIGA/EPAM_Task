package com.epam.campus;

import java.util.List;

public class IntegerSquareSum {

    /**
     *
     * @param list integer list
     * @return sum of squares of all integer
     */
    public static int createStream(List<Integer> list)
    {
        return list.stream().map(n->n*n).reduce(0, Integer::sum);
        //same as list.stream().map(n->n*n).reduce(0,(n1,n2)->n1+n2);
    }
}
