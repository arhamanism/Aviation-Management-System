package com.airportmanagement.dao.impl;

import com.airportmanagement.dao.MaintenanceDAO;
import com.airportmanagement.model.Maintenance;
import com.airportmanagement.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MaintenanceDAOImpl implements MaintenanceDAO {
    
    @Override
    public Maintenance create(Maintenance maintenance) {
        String sql = "INSERT INTO maintenance (aircraft_id, maintenance_type, scheduled_date, status, description, cost) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, maintenance.getAircraftId());
            pstmt.setString(2, maintenance.getMaintenanceType());
            pstmt.setTimestamp(3, maintenance.getScheduledDate());
            pstmt.setString(4, maintenance.getStatus());
            pstmt.setString(5, maintenance.getDescription());
            if (maintenance.getCost() != null) {
                pstmt.setBigDecimal(6, maintenance.getCost());
            } else {
                pstmt.setNull(6, Types.DECIMAL);
            }
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating maintenance failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    maintenance.setMaintenanceId(generatedKeys.getInt(1));
                }
            }
            return maintenance;
        } catch (SQLException e) {
            System.err.println("Error creating maintenance: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public Maintenance findById(int maintenanceId) {
        String sql = "SELECT * FROM maintenance WHERE maintenance_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, maintenanceId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToMaintenance(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error finding maintenance: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<Maintenance> findAll() {
        List<Maintenance> maintenanceList = new ArrayList<>();
        String sql = "SELECT * FROM maintenance ORDER BY scheduled_date";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                maintenanceList.add(mapResultSetToMaintenance(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding all maintenance: " + e.getMessage());
        }
        return maintenanceList;
    }
    
    @Override
    public List<Maintenance> findByAircraftId(int aircraftId) {
        List<Maintenance> maintenanceList = new ArrayList<>();
        String sql = "SELECT * FROM maintenance WHERE aircraft_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, aircraftId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                maintenanceList.add(mapResultSetToMaintenance(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding maintenance by aircraft: " + e.getMessage());
        }
        return maintenanceList;
    }
    
    @Override
    public boolean update(Maintenance maintenance) {
        String sql = "UPDATE maintenance SET aircraft_id = ?, maintenance_type = ?, scheduled_date = ?, completion_date = ?, status = ?, description = ?, cost = ? WHERE maintenance_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, maintenance.getAircraftId());
            pstmt.setString(2, maintenance.getMaintenanceType());
            pstmt.setTimestamp(3, maintenance.getScheduledDate());
            if (maintenance.getCompletionDate() != null) {
                pstmt.setTimestamp(4, maintenance.getCompletionDate());
            } else {
                pstmt.setNull(4, Types.TIMESTAMP);
            }
            pstmt.setString(5, maintenance.getStatus());
            pstmt.setString(6, maintenance.getDescription());
            if (maintenance.getCost() != null) {
                pstmt.setBigDecimal(7, maintenance.getCost());
            } else {
                pstmt.setNull(7, Types.DECIMAL);
            }
            pstmt.setInt(8, maintenance.getMaintenanceId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating maintenance: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean delete(int maintenanceId) {
        String sql = "DELETE FROM maintenance WHERE maintenance_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, maintenanceId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting maintenance: " + e.getMessage());
            return false;
        }
    }
    
    private Maintenance mapResultSetToMaintenance(ResultSet rs) throws SQLException {
        Maintenance maintenance = new Maintenance();
        maintenance.setMaintenanceId(rs.getInt("maintenance_id"));
        maintenance.setAircraftId(rs.getInt("aircraft_id"));
        maintenance.setMaintenanceType(rs.getString("maintenance_type"));
        maintenance.setScheduledDate(rs.getTimestamp("scheduled_date"));
        maintenance.setCompletionDate(rs.getTimestamp("completion_date"));
        maintenance.setStatus(rs.getString("status"));
        maintenance.setDescription(rs.getString("description"));
        maintenance.setCost(rs.getBigDecimal("cost"));
        maintenance.setCreatedAt(rs.getTimestamp("created_at"));
        maintenance.setUpdatedAt(rs.getTimestamp("updated_at"));
        return maintenance;
    }
}

