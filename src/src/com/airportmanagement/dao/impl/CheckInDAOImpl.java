package com.airportmanagement.dao.impl;

import com.airportmanagement.dao.CheckInDAO;
import com.airportmanagement.model.CheckIn;
import com.airportmanagement.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CheckInDAOImpl implements CheckInDAO {
    
    @Override
    public CheckIn create(CheckIn checkIn) {
        String sql = "INSERT INTO checkin (booking_id, seat_assigned, boarding_pass_number, checkin_status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, checkIn.getBookingId());
            pstmt.setString(2, checkIn.getSeatAssigned());
            pstmt.setString(3, checkIn.getBoardingPassNumber());
            pstmt.setString(4, checkIn.getCheckInStatus());
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating check-in failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    checkIn.setCheckInId(generatedKeys.getInt(1));
                }
            }
            return checkIn;
        } catch (SQLException e) {
            System.err.println("Error creating check-in: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public CheckIn findById(int checkInId) {
        String sql = "SELECT * FROM checkin WHERE checkin_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, checkInId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToCheckIn(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error finding check-in: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public CheckIn findByBookingId(int bookingId) {
        String sql = "SELECT * FROM checkin WHERE booking_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, bookingId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToCheckIn(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error finding check-in by booking: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<CheckIn> findAll() {
        List<CheckIn> checkInList = new ArrayList<>();
        String sql = "SELECT * FROM checkin";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                checkInList.add(mapResultSetToCheckIn(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding all check-ins: " + e.getMessage());
        }
        return checkInList;
    }
    
    @Override
    public boolean update(CheckIn checkIn) {
        String sql = "UPDATE checkin SET seat_assigned = ?, boarding_pass_number = ?, checkin_status = ? WHERE checkin_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, checkIn.getSeatAssigned());
            pstmt.setString(2, checkIn.getBoardingPassNumber());
            pstmt.setString(3, checkIn.getCheckInStatus());
            pstmt.setInt(4, checkIn.getCheckInId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating check-in: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean delete(int checkInId) {
        String sql = "DELETE FROM checkin WHERE checkin_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, checkInId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting check-in: " + e.getMessage());
            return false;
        }
    }
    
    private CheckIn mapResultSetToCheckIn(ResultSet rs) throws SQLException {
        CheckIn checkIn = new CheckIn();
        checkIn.setCheckInId(rs.getInt("checkin_id"));
        checkIn.setBookingId(rs.getInt("booking_id"));
        checkIn.setCheckInTime(rs.getTimestamp("checkin_time"));
        checkIn.setSeatAssigned(rs.getString("seat_assigned"));
        checkIn.setBoardingPassNumber(rs.getString("boarding_pass_number"));
        checkIn.setCheckInStatus(rs.getString("checkin_status"));
        return checkIn;
    }
}

