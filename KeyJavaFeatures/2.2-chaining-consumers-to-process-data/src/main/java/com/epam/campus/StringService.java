package com.epam.campus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StringService {
    List<String> list=new ArrayList<>();

    /**
     * adds string to list
     * @param string input
     */
       public void addString(String string){
           list.add(string);
       }

    /**
     * to get string list
     * @return unmodifiable list
     */
    public List<String> getStrings(){
           return Collections.unmodifiableList(list);
       }
}
