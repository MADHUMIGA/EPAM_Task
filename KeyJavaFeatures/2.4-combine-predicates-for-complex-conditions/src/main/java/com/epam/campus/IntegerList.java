package com.epam.campus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class IntegerList {

    private final List<Integer> list=new ArrayList<>();

    /**
     * add element to list
     * @param num input
     */
    void addNumber(int num){
        list.add(num);
    }

    /**
     *
     * @return unmodifiable list
     */
    public List<Integer> getList(){
        return Collections.unmodifiableList(list);
    }


}
