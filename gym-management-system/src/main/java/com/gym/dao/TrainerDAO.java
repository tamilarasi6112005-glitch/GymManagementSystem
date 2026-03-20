package com.gym.dao;

import com.gym.db.DBConnection;
import com.gym.model.Trainer;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class TrainerDAO {

    public void addTrainer(Trainer t) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO trainers VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, t.getId());
            ps.setString(2, t.getName());
            ps.setString(3, t.getSpecialty());
            ps.executeUpdate();
            System.out.println("Trainer added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}