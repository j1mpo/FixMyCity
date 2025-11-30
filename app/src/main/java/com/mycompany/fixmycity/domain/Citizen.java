package com.mycompany.fixmycity.domain;

public class Citizen extends User{

    private int citizenId;
    private String address;
    private int afm;
    private int phoneNum;

    public int getCitizenId() {
        return citizenId;
    }

    public String getAddress() {
        return address;
    }

    public int getAfm() {
        return afm;
    }

    public int getPhoneNum() {
        return phoneNum;
    }


}
