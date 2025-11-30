package com.mycompany.fixmycity.domain;

import java.util.List;

public class UserControl {

    private int counter;



    public List<User> allUsers;
    private List<Citizen> citizens;
    private List<Employee> employees;


    public int getCounter() {
        return counter;
    }

    public List<User> getAllUsers() {
        return allUsers;
    }

    public List<Citizen> getCitizens() {
        return citizens;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public User login(String email, String password) {
        for (User u : allUsers) {
            if (u.getEmail().equals(email) &&
                    u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

}
