package com.airportmanagement.dao.impl;

import com.airportmanagement.dao.FlightStatusDAO;
import com.airportmanagement.model.FlightStatus;
import com.airportmanagement.util.DatabaseConnection;

import java.sql.*;

public class FlightStatusDAOImpl implements FlightStatusDAO {
    
    @Override
    public FlightStatus create(FlightStatus flightStatus) {
        String sql = "INSERT INTO flight_status (flight_id, status, actual_departure, actual_arrival, delay_reason) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, flightStatus.getFlightId());
            pstmt.setString(2, flightStatus.getStatus());
            if (flightStatus.getActualDeparture() != null) {
                pstmt.setTimestamp(3, flightStatus.getActualDeparture());
            } else {
                pstmt.setNull(3, Types.TIMESTAMP);
            }
            if (flightStatus.getActualArrival() != null) {
                pstmt.setTimestamp(4, flightStatus.getActualArrival());
            } else {
                pstmt.setNull(4, Types.TIMESTAMP);
            }
            pstmt.setString(5, flightStatus.getDelayReason());
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating flight status failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    flightStatus.setStatusId(generatedKeys.getInt(1));
                }
            }
            return flightStatus;
        } catch (SQLException e) {
            System.err.println("Error creating flight status: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public FlightStatus findByFlightId(int flightId) {
        String sql = "SELECT * FROM flight_status WHERE flight_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, flightId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToFlightStatus(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error finding flight status: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public boolean update(FlightStatus flightStatus) {
        String sql = "UPDATE flight_status SET status = ?, actual_departure = ?, actual_arrival = ?, delay_reason = ? WHERE status_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, flightStatus.getStatus());
            if (flightStatus.getActualDeparture() != null) {
                pstmt.setTimestamp(2, flightStatus.getActualDeparture());
            } else {
                pstmt.setNull(2, Types.TIMESTAMP);
            }
            if (flightStatus.getActualArrival() != null) {
                pstmt.setTimestamp(3, flightStatus.getActualArrival());
            } else {
                pstmt.setNull(3, Types.TIMESTAMP);
            }
            pstmt.setString(4, flightStatus.getDelayReason());
            pstmt.setInt(5, flightStatus.getStatusId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating flight status: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean delete(int statusId) {
        String sql = "DELETE FROM flight_status WHERE status_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, statusId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting flight status: " + e.getMessage());
            return false;
        }
    }
    
    private FlightStatus mapResultSetToFlightStatus(ResultSet rs) throws SQLException {
        FlightStatus flightStatus = new FlightStatus();
        flightStatus.setStatusId(rs.getInt("status_id"));
        flightStatus.setFlightId(rs.getInt("flight_id"));
        flightStatus.setStatus(rs.getString("status"));
        flightStatus.setActualDeparture(rs.getTimestamp("actual_departure"));
        flightStatus.setActualArrival(rs.getTimestamp("actual_arrival"));
        flightStatus.setDelayReason(rs.getString("delay_reason"));
        flightStatus.setUpdatedAt(rs.getTimestamp("updated_at"));
        return flightStatus;
    }
}

