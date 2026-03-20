package com.gym.model;

public class Member {
    private int id;
    private String name;
    private String membershipType;

    public Member(int id, String name, String membershipType) {
        this.id = id;
        this.name = name;
        this.membershipType = membershipType;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getMembershipType() { return membershipType; }
}