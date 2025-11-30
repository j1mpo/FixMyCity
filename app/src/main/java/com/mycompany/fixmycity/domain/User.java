package com.mycompany.fixmycity.domain;
abstract class User {

    private int userId;
    private String firstName;
    private String lastName;
    private String email;
    private String password;

    public int getUserId() {
        return userId;
    }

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


}
