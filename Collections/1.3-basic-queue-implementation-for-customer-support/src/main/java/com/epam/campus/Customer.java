package com.epam.campus;

/**
 * Customer Class
 */
public class Customer {
    private final String name;
    private final String issue;
    private final Priority priority;

    public Customer(String name, String issue, Priority priority) {
        this.name = name;
        this.issue = issue;
        this.priority = priority;
    }

    public String getName() {
        return name;
    }

    public String getIssue() {
        return issue;
    }

    public Priority getPriority() {
        return priority;
    }

    @Override
    public String toString(){
        return " [name="+name+" | issue="+issue+" | priority="+priority+"]";
    }
}
