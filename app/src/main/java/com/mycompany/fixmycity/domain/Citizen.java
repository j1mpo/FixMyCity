package com.mycompany.fixmycity.domain;

import java.util.ArrayList;
import java.util.List;

public class Citizen extends User{

    private String address;
    private String phoneNum;
    private String role = "Δημότης";
    private List<Integer> upVotedRequestIds = new ArrayList<>();
    private List<Integer> reportedRequestIds = new ArrayList<>();

    public String getAddress() {
        return address;
    }
    public String getPhoneNum() {
        return phoneNum;
    }

    public Citizen(int userId, String username, String firstName, String lastName, String email, String password, String address, String phoneNum) {
        super(userId, username, firstName, lastName, email, password);
        this.address = address;
        this.phoneNum = phoneNum;
        this.upVotedRequestIds = new ArrayList<>();
        this.reportedRequestIds = new ArrayList<>();
    }

    public List<Integer> getUpvotedRequestIds() { return upVotedRequestIds; }
    public List<Integer> getReportedRequestIds() { return reportedRequestIds; }
}
