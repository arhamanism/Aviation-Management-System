package com.airportmanagement.dao.impl;

import com.airportmanagement.dao.AircraftDAO;
import com.airportmanagement.model.Aircraft;
import com.airportmanagement.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AircraftDAOImpl implements AircraftDAO {
    
    @Override
    public Aircraft create(Aircraft aircraft) {
        String sql = "INSERT INTO aircraft (registration_number, model, capacity, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, aircraft.getRegistrationNumber());
            pstmt.setString(2, aircraft.getModel());
            pstmt.setInt(3, aircraft.getCapacity());
            pstmt.setString(4, aircraft.getStatus());
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating aircraft failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    aircraft.setAircraftId(generatedKeys.getInt(1));
                }
            }
            return aircraft;
        } catch (SQLException e) {
            System.err.println("Error creating aircraft: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public Aircraft findById(int aircraftId) {
        String sql = "SELECT * FROM aircraft WHERE aircraft_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, aircraftId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToAircraft(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error finding aircraft: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<Aircraft> findAll() {
        List<Aircraft> aircraftList = new ArrayList<>();
        String sql = "SELECT * FROM aircraft";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                aircraftList.add(mapResultSetToAircraft(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding all aircraft: " + e.getMessage());
        }
        return aircraftList;
    }
    
    @Override
    public boolean update(Aircraft aircraft) {
        String sql = "UPDATE aircraft SET registration_number = ?, model = ?, capacity = ?, status = ? WHERE aircraft_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, aircraft.getRegistrationNumber());
            pstmt.setString(2, aircraft.getModel());
            pstmt.setInt(3, aircraft.getCapacity());
            pstmt.setString(4, aircraft.getStatus());
            pstmt.setInt(5, aircraft.getAircraftId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating aircraft: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean delete(int aircraftId) {
        String sql = "DELETE FROM aircraft WHERE aircraft_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, aircraftId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting aircraft: " + e.getMessage());
            return false;
        }
    }
    
    private Aircraft mapResultSetToAircraft(ResultSet rs) throws SQLException {
        Aircraft aircraft = new Aircraft();
        aircraft.setAircraftId(rs.getInt("aircraft_id"));
        aircraft.setRegistrationNumber(rs.getString("registration_number"));
        aircraft.setModel(rs.getString("model"));
        aircraft.setCapacity(rs.getInt("capacity"));
        aircraft.setStatus(rs.getString("status"));
        aircraft.setCreatedAt(rs.getTimestamp("created_at"));
        aircraft.setUpdatedAt(rs.getTimestamp("updated_at"));
        return aircraft;
    }
}

