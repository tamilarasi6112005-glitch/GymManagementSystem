package com.gym.dao;

import com.gym.db.DBConnection;
import com.gym.model.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class MemberDAO {

    public void addMember(Member m) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO members VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, m.getId());
            ps.setString(2, m.getName());
            ps.setString(3, m.getMembershipType());
            ps.executeUpdate();
            System.out.println("Member added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}