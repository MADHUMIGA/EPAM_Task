package com.epam.campus;

import java.time.*;
import java.util.*;

/**
 * Task Class to hold task properties
 */
public class Task {
    private static int count=1;
    private final int id;
    private final String taskName;
    private final String taskDescription;
    private final Priority priority;

    public Task(String taskName, String taskDescription, Priority priority) {
        this.id=count++;
        this.taskName = taskName;
        this.taskDescription = taskDescription;
        this.priority = priority;
    }

    public int getId() {
        return id;
    }

    public String getTaskName() {
        return taskName;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public Priority getpriority() {
        return priority;
    }

    @Override
    public String toString(){
        return "TaskId: "+id+" | TaskName: "+taskName+" | TaskDescription: "+taskDescription+" | priority: "+priority;
    }
}
