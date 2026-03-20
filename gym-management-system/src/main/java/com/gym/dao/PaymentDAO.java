package com.gym.dao;

import com.gym.db.DBConnection;
import com.gym.model.Payment;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class PaymentDAO {

    public void addPayment(Payment p) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO payments VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, p.getId());
            ps.setInt(2, p.getMemberId());
            ps.setDouble(3, p.getAmount());
            ps.executeUpdate();
            System.out.println("Payment recorded!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}