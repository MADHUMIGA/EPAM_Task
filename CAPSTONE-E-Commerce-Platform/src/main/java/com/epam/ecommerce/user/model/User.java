package com.epam.ecommerce.user.model;

public class User {

    private final int id;
    private String name;
    private String email;
    private String password;
    private final Role role;

    public User(int id,String name, String email,String password,Role role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password=password;
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Role getRole() {
        return role;
    }

    public String getPassword() {
        return password;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
