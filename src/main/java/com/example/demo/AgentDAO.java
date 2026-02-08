package com.example.demo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AgentDAO {
    public void saveAgent(Agent agent, int agencyId) {
        String sql = "INSERT INTO agents (name, agency_id) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, agent.getAgentName());
            pstmt.setInt(2, agencyId);
            pstmt.executeUpdate();
            System.out.println("Agent " + agent.getAgentName() + " saved!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}