package com.example.demo;

import java.sql.*;

public class RealEstateAgencyDAO {
    public int saveAgency(RealEstateAgency agency) {
        String sql = "INSERT INTO agencies (name) VALUES (?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, agency.getAgencyName());
            pstmt.executeUpdate();

            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1); // Return the new ID
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
}