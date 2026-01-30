package com.airportmanagement.dao.impl;

import com.airportmanagement.dao.TerminalDAO;
import com.airportmanagement.model.Terminal;
import com.airportmanagement.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TerminalDAOImpl implements TerminalDAO {
    
    @Override
    public Terminal create(Terminal terminal) {
        String sql = "INSERT INTO terminals (terminal_name, capacity, status) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, terminal.getTerminalName());
            pstmt.setInt(2, terminal.getCapacity());
            pstmt.setString(3, terminal.getStatus());
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating terminal failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    terminal.setTerminalId(generatedKeys.getInt(1));
                }
            }
            return terminal;
        } catch (SQLException e) {
            System.err.println("Error creating terminal: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public Terminal findById(int terminalId) {
        String sql = "SELECT * FROM terminals WHERE terminal_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, terminalId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToTerminal(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error finding terminal: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<Terminal> findAll() {
        List<Terminal> terminalList = new ArrayList<>();
        String sql = "SELECT * FROM terminals";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                terminalList.add(mapResultSetToTerminal(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding all terminals: " + e.getMessage());
        }
        return terminalList;
    }
    
    @Override
    public boolean update(Terminal terminal) {
        String sql = "UPDATE terminals SET terminal_name = ?, capacity = ?, status = ? WHERE terminal_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, terminal.getTerminalName());
            pstmt.setInt(2, terminal.getCapacity());
            pstmt.setString(3, terminal.getStatus());
            pstmt.setInt(4, terminal.getTerminalId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating terminal: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean delete(int terminalId) {
        String sql = "DELETE FROM terminals WHERE terminal_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, terminalId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting terminal: " + e.getMessage());
            return false;
        }
    }
    
    private Terminal mapResultSetToTerminal(ResultSet rs) throws SQLException {
        Terminal terminal = new Terminal();
        terminal.setTerminalId(rs.getInt("terminal_id"));
        terminal.setTerminalName(rs.getString("terminal_name"));
        terminal.setCapacity(rs.getInt("capacity"));
        terminal.setStatus(rs.getString("status"));
        terminal.setCreatedAt(rs.getTimestamp("created_at"));
        return terminal;
    }
}

