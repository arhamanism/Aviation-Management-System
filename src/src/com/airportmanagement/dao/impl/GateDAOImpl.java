package com.airportmanagement.dao.impl;

import com.airportmanagement.dao.GateDAO;
import com.airportmanagement.model.Gate;
import com.airportmanagement.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GateDAOImpl implements GateDAO {
    
    @Override
    public Gate create(Gate gate) {
        String sql = "INSERT INTO gates (gate_number, terminal_id, status) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, gate.getGateNumber());
            pstmt.setInt(2, gate.getTerminalId());
            pstmt.setString(3, gate.getStatus());
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating gate failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    gate.setGateId(generatedKeys.getInt(1));
                }
            }
            return gate;
        } catch (SQLException e) {
            System.err.println("Error creating gate: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public Gate findById(int gateId) {
        String sql = "SELECT * FROM gates WHERE gate_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, gateId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToGate(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error finding gate: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<Gate> findAll() {
        List<Gate> gateList = new ArrayList<>();
        String sql = "SELECT * FROM gates";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                gateList.add(mapResultSetToGate(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding all gates: " + e.getMessage());
        }
        return gateList;
    }
    
    @Override
    public List<Gate> findByTerminalId(int terminalId) {
        List<Gate> gateList = new ArrayList<>();
        String sql = "SELECT * FROM gates WHERE terminal_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, terminalId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                gateList.add(mapResultSetToGate(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding gates by terminal: " + e.getMessage());
        }
        return gateList;
    }
    
    @Override
    public boolean update(Gate gate) {
        String sql = "UPDATE gates SET gate_number = ?, terminal_id = ?, status = ? WHERE gate_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, gate.getGateNumber());
            pstmt.setInt(2, gate.getTerminalId());
            pstmt.setString(3, gate.getStatus());
            pstmt.setInt(4, gate.getGateId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating gate: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean delete(int gateId) {
        String sql = "DELETE FROM gates WHERE gate_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, gateId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting gate: " + e.getMessage());
            return false;
        }
    }
    
    private Gate mapResultSetToGate(ResultSet rs) throws SQLException {
        Gate gate = new Gate();
        gate.setGateId(rs.getInt("gate_id"));
        gate.setGateNumber(rs.getString("gate_number"));
        gate.setTerminalId(rs.getInt("terminal_id"));
        gate.setStatus(rs.getString("status"));
        gate.setCreatedAt(rs.getTimestamp("created_at"));
        return gate;
    }
}

