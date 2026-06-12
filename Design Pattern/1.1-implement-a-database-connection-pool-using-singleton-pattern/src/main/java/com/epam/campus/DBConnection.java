package com.epam.campus;

public class DBConnection {
    private final int id;

    public DBConnection(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void connect(){
        System.out.println("Connection established using :"+id);
    }
}
