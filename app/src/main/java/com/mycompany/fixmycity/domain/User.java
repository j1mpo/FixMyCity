package com.mycompany.fixmycity.domain;

public abstract class User {

    private final int userId;
    private String username ;
    private final String firstName;
    private final String lastName;
    private final String email;
    private String password;
    private String role;

    public int getUserId() {
        return userId;
    }
    public String getUsername() { return username; }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public String getEmail() {
        return email;
    }
    public String getPassword() {
        return password;
    }
    public String getFullName() { return getFirstName() + " " + getLastName() ;}

    public User(int userId, String username, String firstName, String lastName, String email,
                String password) {
        this.userId = userId;
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }


    public String getRole() { return role; }
}
