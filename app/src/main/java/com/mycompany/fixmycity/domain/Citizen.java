package com.mycompany.fixmycity.domain;

import java.util.ArrayList;
import java.util.List;

public class Citizen extends User{

    private String address;
    private int phoneNum;
    private String role = "Δημότης";
    List<Integer> upVotedRequestIds = new ArrayList<>();

    public String getAddress() {
        return address;
    }
    public int getPhoneNum() {
        return phoneNum;
    }

    public Citizen(int userId, String username, String firstName, String lastName, String email, String password) {
        super(userId, username, firstName, lastName, email, password);
        this.upVotedRequestIds = new ArrayList<>();
    }

    public List<Integer> getUpvotedRequestIds() { return upVotedRequestIds; }
}
