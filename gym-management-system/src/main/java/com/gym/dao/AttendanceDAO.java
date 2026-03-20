package com.gym.dao;

import com.gym.db.DBConnection;
import com.gym.model.Attendance;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AttendanceDAO {

    public void markAttendance(Attendance a) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO attendance VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, a.getId());
            ps.setInt(2, a.getMemberId());
            ps.setString(3, a.getDate());
            ps.executeUpdate();
            System.out.println("Attendance marked!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}