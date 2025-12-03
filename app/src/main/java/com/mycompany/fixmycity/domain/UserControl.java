package com.mycompany.fixmycity.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class UserControl {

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
    public User getUserByUsername(String username) { return userDatabase.get(username); }


    public Citizen registerCitizen(String username, String firstName, String lastName,
                                   String email, String afm, String address, int phoneNum, String password) {
        if (userDatabase.containsKey(username) || userDatabase.containsKey(afm)) {
            return null;
        }

        Citizen newCitizen = new Citizen(nextCitizenId++, username, firstName, lastName, email, password);
        userDatabase.put(username, newCitizen);
        citizens.add(newCitizen);
        allUsers.add(newCitizen);
        return newCitizen;
    }

    public User login(String username, String password) {
        User u = getUserByUsername(username);
        if (u != null){
            if (u.getPassword().equals(password)){
                return u;
            }
        }
        return null;
    }

    public UserControl() {
    }
}
