package com.mycompany.fixmycity.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class UserControl {

    private static UserControl instance;
    private User currentUser;

    public static UserControl getInstance() {
        if (instance == null) {
            instance = new UserControl();
        }
        return instance;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    List<User> allUsers = new ArrayList<>();
    List<Citizen> citizens = new ArrayList<>();
    List<Employee> employees = new ArrayList<>();
    
    public List<User> getAllUsers() { return allUsers; }
    public List<Citizen> getCitizens() {
        return citizens;
    }
    public List<Employee> getEmployees() {
        return employees;
    }

    private Map<String, User> userDatabase = new HashMap<>();
    private int nextCitizenId = 100000;
    private int nextEmployeeId = 200000;
    
    public User getUserByEmail(String email) { return userDatabase.get(email); }

    public User getUserByUsername(String username) {
        for (User user : allUsers) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }

    public Citizen registerCitizen(String username, String firstName, String lastName,
                                   String email, String address, String phoneNum, String password) {
        if (userDatabase.containsKey(email) || getUserByUsername(username) != null) {
            return null;
        }

        Citizen newCitizen = new Citizen(nextCitizenId++, username, firstName, lastName, email, password, address, phoneNum);
        userDatabase.put(email, newCitizen);
        citizens.add(newCitizen);
        allUsers.add(newCitizen);
        return newCitizen;
    }

    public Employee registerEmployee(String username, String firstName, String lastName,
                                   String email, String password) {
        if (userDatabase.containsKey(email) || getUserByUsername(username) != null) {
            return null;
        }

        Employee newEmployee = new Employee(nextEmployeeId++, username, firstName, lastName, email, password);
        userDatabase.put(email, newEmployee);
        employees.add(newEmployee);
        allUsers.add(newEmployee);
        return newEmployee;
    }

    public User login(String email, String password) {
        User u = userDatabase.get(email);
        if (u != null){
            if (u.getPassword().equals(password)){
                currentUser = u;
                return u;
            }
        }
        return null;
    }

    private UserControl() {
    }
}
