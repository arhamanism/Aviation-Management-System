package com.airportmanagement.dao.impl;

import com.airportmanagement.dao.SecurityLogDAO;
import com.airportmanagement.model.SecurityLog;
import com.airportmanagement.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SecurityLogDAOImpl implements SecurityLogDAO {
    
    @Override
    public SecurityLog create(SecurityLog securityLog) {
        String sql = "INSERT INTO security_logs (passenger_id, staff_id, clearance_type, clearance_status, notes) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            if (securityLog.getPassengerId() != null) {
                pstmt.setInt(1, securityLog.getPassengerId());
            } else {
                pstmt.setNull(1, Types.INTEGER);
            }
            if (securityLog.getStaffId() != null) {
                pstmt.setInt(2, securityLog.getStaffId());
            } else {
                pstmt.setNull(2, Types.INTEGER);
            }
            pstmt.setString(3, securityLog.getClearanceType());
            pstmt.setString(4, securityLog.getClearanceStatus());
            pstmt.setString(5, securityLog.getNotes());
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating security log failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    securityLog.setLogId(generatedKeys.getInt(1));
                }
            }
            return securityLog;
        } catch (SQLException e) {
            System.err.println("Error creating security log: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public SecurityLog findById(int logId) {
        String sql = "SELECT * FROM security_logs WHERE log_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, logId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToSecurityLog(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error finding security log: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<SecurityLog> findAll() {
        List<SecurityLog> logList = new ArrayList<>();
        String sql = "SELECT * FROM security_logs ORDER BY security_check_time DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                logList.add(mapResultSetToSecurityLog(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding all security logs: " + e.getMessage());
        }
        return logList;
    }
    
    @Override
    public List<SecurityLog> findByPassengerId(int passengerId) {
        List<SecurityLog> logList = new ArrayList<>();
        String sql = "SELECT * FROM security_logs WHERE passenger_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, passengerId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                logList.add(mapResultSetToSecurityLog(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding security logs by passenger: " + e.getMessage());
        }
        return logList;
    }
    
    @Override
    public List<SecurityLog> findByStaffId(int staffId) {
        List<SecurityLog> logList = new ArrayList<>();
        String sql = "SELECT * FROM security_logs WHERE staff_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, staffId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                logList.add(mapResultSetToSecurityLog(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding security logs by staff: " + e.getMessage());
        }
        return logList;
    }
    
    @Override
    public boolean update(SecurityLog securityLog) {
        String sql = "UPDATE security_logs SET passenger_id = ?, staff_id = ?, clearance_type = ?, clearance_status = ?, notes = ? WHERE log_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            if (securityLog.getPassengerId() != null) {
                pstmt.setInt(1, securityLog.getPassengerId());
            } else {
                pstmt.setNull(1, Types.INTEGER);
            }
            if (securityLog.getStaffId() != null) {
                pstmt.setInt(2, securityLog.getStaffId());
            } else {
                pstmt.setNull(2, Types.INTEGER);
            }
            pstmt.setString(3, securityLog.getClearanceType());
            pstmt.setString(4, securityLog.getClearanceStatus());
            pstmt.setString(5, securityLog.getNotes());
            pstmt.setInt(6, securityLog.getLogId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating security log: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean delete(int logId) {
        String sql = "DELETE FROM security_logs WHERE log_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, logId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting security log: " + e.getMessage());
            return false;
        }
    }
    
    private SecurityLog mapResultSetToSecurityLog(ResultSet rs) throws SQLException {
        SecurityLog securityLog = new SecurityLog();
        securityLog.setLogId(rs.getInt("log_id"));
        int passengerId = rs.getInt("passenger_id");
        securityLog.setPassengerId(rs.wasNull() ? null : passengerId);
        int staffId = rs.getInt("staff_id");
        securityLog.setStaffId(rs.wasNull() ? null : staffId);
        securityLog.setClearanceType(rs.getString("clearance_type"));
        securityLog.setClearanceStatus(rs.getString("clearance_status"));
        securityLog.setSecurityCheckTime(rs.getTimestamp("security_check_time"));
        securityLog.setNotes(rs.getString("notes"));
        return securityLog;
    }
}

