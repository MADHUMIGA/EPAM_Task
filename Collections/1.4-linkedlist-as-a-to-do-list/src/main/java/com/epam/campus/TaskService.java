package com.epam.campus;

import java.util.*;

public class TaskService {

    List<Task> tasks=new LinkedList<>();

    /**
     * adds task to list
     * @param task new task object
     */
    public void addTask(Task task){
        tasks.add(task);
    }

    /**
     * removes task in list
     * @param taskId task id
     */
    public boolean removeTask(int taskId) {
        Iterator<Task> iterator = tasks.iterator();

        while (iterator.hasNext()) {
            Task task = iterator.next();
            if (task.getId() == taskId) {
                iterator.remove();   // safe removal
                return true;
            }
        }
        return false;
    }

    /**
     * prints task
     */
    public void printTask(){
        for(Task task : tasks){
            System.out.println(task);
        }
    }


}
