package com.gym.model;

public class Attendance {
    private int id;
    private int memberId;
    private String date;

    public Attendance(int id, int memberId, String date) {
        this.id = id;
        this.memberId = memberId;
        this.date = date;
    }

    public int getId() { return id; }
    public int getMemberId() { return memberId; }
    public String getDate() { return date; }
}