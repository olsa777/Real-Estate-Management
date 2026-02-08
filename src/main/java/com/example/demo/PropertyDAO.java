package com.example.demo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PropertyDAO {

    // CREATE: Save property with a link to an agency
    public int saveProperty(Property property, int agencyId) {
        String sql = "INSERT INTO properties (address, price, agency_id) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, property.getAddress());
            pstmt.setDouble(2, property.getPrice());
            pstmt.setInt(3, agencyId);
            pstmt.executeUpdate();

            // Получаем ID, который сгенерировал PostgreSQL
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                int generatedId = rs.getInt(1);
                property.setId(generatedId); // Обновляем ID в самом объекте!
                return generatedId;
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return -1;
    }

    // READ: Fetch all properties from the database
    public List<Property> getAllProperties() {
        List<Property> properties = new ArrayList<>();
        // Обязательно добавьте 'id' в SELECT
        String sql = "SELECT id, address, price FROM properties";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                // Читаем ID из колонки базы данных
                int id = rs.getInt("id");
                String address = rs.getString("address");
                double price = rs.getDouble("price");

                // Создаем объект с реальным ID
                properties.add(new Property(id, address, price));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return properties;
    }

    public void deletePropertyById(int id) {
        String sql = "DELETE FROM properties WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Property with ID " + id + " has been deleted.");
            } else {
                System.out.println("No property found with ID: " + id);
            }
        } catch (SQLException e) {
            System.out.println("Error deleting property: " + e.getMessage());
        }
    }
    public void updateProperty(int id, String newAddress, double newPrice) {
        String sql = "UPDATE properties SET address = ?, price = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newAddress);
            pstmt.setDouble(2, newPrice);
            pstmt.setInt(3, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Property ID " + id + " updated successfully!");
            } else {
                System.out.println("No property found with ID " + id);
            }

        } catch (SQLException e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }


}