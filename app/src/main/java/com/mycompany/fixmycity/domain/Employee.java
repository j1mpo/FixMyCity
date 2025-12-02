package com.mycompany.fixmycity.domain;

public class Employee extends User{

    private Category department;
    private String role = "Υπάλληλος";
    public Employee(int userId, String username, String firstName, String lastName, String email, String password) {
        super(userId, username, firstName, lastName, email, password);
    }
    public Category getDepartment() { return department; }
}
