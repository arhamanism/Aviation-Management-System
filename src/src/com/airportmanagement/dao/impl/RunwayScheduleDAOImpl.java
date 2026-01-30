package com.airportmanagement.dao.impl;

import com.airportmanagement.dao.RunwayScheduleDAO;
import com.airportmanagement.model.RunwaySchedule;
import com.airportmanagement.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RunwayScheduleDAOImpl implements RunwayScheduleDAO {
    
    @Override
    public RunwaySchedule create(RunwaySchedule schedule) {
        String sql = "INSERT INTO runway_schedule (flight_id, runway_number, scheduled_time, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, schedule.getFlightId());
            pstmt.setString(2, schedule.getRunwayNumber());
            pstmt.setTimestamp(3, schedule.getScheduledTime());
            pstmt.setString(4, schedule.getStatus());
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating runway schedule failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    schedule.setScheduleId(generatedKeys.getInt(1));
                }
            }
            return schedule;
        } catch (SQLException e) {
            System.err.println("Error creating runway schedule: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public RunwaySchedule findById(int scheduleId) {
        String sql = "SELECT * FROM runway_schedule WHERE schedule_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, scheduleId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToRunwaySchedule(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error finding runway schedule: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<RunwaySchedule> findByFlightId(int flightId) {
        List<RunwaySchedule> scheduleList = new ArrayList<>();
        String sql = "SELECT * FROM runway_schedule WHERE flight_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, flightId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                scheduleList.add(mapResultSetToRunwaySchedule(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding runway schedules by flight: " + e.getMessage());
        }
        return scheduleList;
    }
    
    @Override
    public List<RunwaySchedule> findByRunwayNumber(String runwayNumber) {
        List<RunwaySchedule> scheduleList = new ArrayList<>();
        String sql = "SELECT * FROM runway_schedule WHERE runway_number = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, runwayNumber);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                scheduleList.add(mapResultSetToRunwaySchedule(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding runway schedules by runway: " + e.getMessage());
        }
        return scheduleList;
    }
    
    @Override
    public List<RunwaySchedule> findAll() {
        List<RunwaySchedule> scheduleList = new ArrayList<>();
        String sql = "SELECT * FROM runway_schedule";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                scheduleList.add(mapResultSetToRunwaySchedule(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding all runway schedules: " + e.getMessage());
        }
        return scheduleList;
    }
    
    @Override
    public boolean update(RunwaySchedule schedule) {
        String sql = "UPDATE runway_schedule SET flight_id = ?, runway_number = ?, scheduled_time = ?, status = ? WHERE schedule_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, schedule.getFlightId());
            pstmt.setString(2, schedule.getRunwayNumber());
            pstmt.setTimestamp(3, schedule.getScheduledTime());
            pstmt.setString(4, schedule.getStatus());
            pstmt.setInt(5, schedule.getScheduleId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating runway schedule: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean delete(int scheduleId) {
        String sql = "DELETE FROM runway_schedule WHERE schedule_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, scheduleId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting runway schedule: " + e.getMessage());
            return false;
        }
    }
    
    private RunwaySchedule mapResultSetToRunwaySchedule(ResultSet rs) throws SQLException {
        RunwaySchedule schedule = new RunwaySchedule();
        schedule.setScheduleId(rs.getInt("schedule_id"));
        schedule.setFlightId(rs.getInt("flight_id"));
        schedule.setRunwayNumber(rs.getString("runway_number"));
        schedule.setScheduledTime(rs.getTimestamp("scheduled_time"));
        schedule.setStatus(rs.getString("status"));
        schedule.setCreatedAt(rs.getTimestamp("created_at"));
        return schedule;
    }
}

