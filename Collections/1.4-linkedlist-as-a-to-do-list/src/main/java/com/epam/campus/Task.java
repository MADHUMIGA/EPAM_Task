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
    private final LocalDate taskDeadline;

    public Task(String taskName, String taskDescription, LocalDate taskDeadline) {
        this.id=count++;
        this.taskName = taskName;
        this.taskDescription = taskDescription;
        this.taskDeadline = taskDeadline;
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

    public LocalDate getTaskDeadline() {
        return taskDeadline;
    }

    @Override
    public String toString(){
        return "TaskId: "+id+" | TaskName: "+taskName+" | TaskDescription: "+taskDescription+" | TaskDeadLine: "+taskDeadline;
    }
}
