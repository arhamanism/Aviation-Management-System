package com.airportmanagement.dao.impl;

import com.airportmanagement.dao.FlightDAO;
import com.airportmanagement.model.Flight;
import com.airportmanagement.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FlightDAOImpl implements FlightDAO {
    
    @Override
    public Flight create(Flight flight) {
        String sql = "INSERT INTO flights (flight_number, aircraft_id, origin, destination, scheduled_departure, scheduled_arrival, gate_id, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, flight.getFlightNumber());
            pstmt.setInt(2, flight.getAircraftId());
            pstmt.setString(3, flight.getOrigin());
            pstmt.setString(4, flight.getDestination());
            pstmt.setTimestamp(5, flight.getScheduledDeparture());
            pstmt.setTimestamp(6, flight.getScheduledArrival());
            if (flight.getGateId() != null) {
                pstmt.setInt(7, flight.getGateId());
            } else {
                pstmt.setNull(7, Types.INTEGER);
            }
            pstmt.setString(8, flight.getStatus());
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating flight failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    flight.setFlightId(generatedKeys.getInt(1));
                }
            }
            return flight;
        } catch (SQLException e) {
            System.err.println("Error creating flight: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public Flight findById(int flightId) {
        String sql = "SELECT * FROM flights WHERE flight_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, flightId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToFlight(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error finding flight: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public Flight findByFlightNumber(String flightNumber) {
        String sql = "SELECT * FROM flights WHERE flight_number = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, flightNumber);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToFlight(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error finding flight by number: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<Flight> findAll() {
        List<Flight> flightList = new ArrayList<>();
        String sql = "SELECT * FROM flights ORDER BY scheduled_departure";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                flightList.add(mapResultSetToFlight(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding all flights: " + e.getMessage());
        }
        return flightList;
    }
    
    @Override
    public List<Flight> findByDate(Timestamp date) {
        List<Flight> flightList = new ArrayList<>();
        String sql = "SELECT * FROM flights WHERE DATE(scheduled_departure) = DATE(?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setTimestamp(1, date);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                flightList.add(mapResultSetToFlight(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding flights by date: " + e.getMessage());
        }
        return flightList;
    }
    
    @Override
    public List<Flight> findByStatus(String status) {
        List<Flight> flightList = new ArrayList<>();
        String sql = "SELECT * FROM flights WHERE status = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, status);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                flightList.add(mapResultSetToFlight(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding flights by status: " + e.getMessage());
        }
        return flightList;
    }
    
    @Override
    public List<Flight> searchFlights(String origin, String destination, Timestamp date) {
        List<Flight> flightList = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM flights WHERE 1=1");
        List<Object> params = new ArrayList<>();
        
        if (origin != null && !origin.trim().isEmpty()) {
            sql.append(" AND origin LIKE ?");
            params.add("%" + origin + "%");
        }
        if (destination != null && !destination.trim().isEmpty()) {
            sql.append(" AND destination LIKE ?");
            params.add("%" + destination + "%");
        }
        if (date != null) {
            sql.append(" AND DATE(scheduled_departure) = DATE(?)");
            params.add(date);
        }
        
        sql.append(" AND status != 'CANCELLED' ORDER BY scheduled_departure");
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {
            
            for (int i = 0; i < params.size(); i++) {
                if (params.get(i) instanceof Timestamp) {
                    pstmt.setTimestamp(i + 1, (Timestamp) params.get(i));
                } else {
                    pstmt.setString(i + 1, (String) params.get(i));
                }
            }
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                flightList.add(mapResultSetToFlight(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error searching flights: " + e.getMessage());
        }
        return flightList;
    }
    
    @Override
    public boolean update(Flight flight) {
        String sql = "UPDATE flights SET flight_number = ?, aircraft_id = ?, origin = ?, destination = ?, scheduled_departure = ?, scheduled_arrival = ?, gate_id = ?, status = ? WHERE flight_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, flight.getFlightNumber());
            pstmt.setInt(2, flight.getAircraftId());
            pstmt.setString(3, flight.getOrigin());
            pstmt.setString(4, flight.getDestination());
            pstmt.setTimestamp(5, flight.getScheduledDeparture());
            pstmt.setTimestamp(6, flight.getScheduledArrival());
            if (flight.getGateId() != null) {
                pstmt.setInt(7, flight.getGateId());
            } else {
                pstmt.setNull(7, Types.INTEGER);
            }
            pstmt.setString(8, flight.getStatus());
            pstmt.setInt(9, flight.getFlightId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating flight: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean delete(int flightId) {
        String sql = "DELETE FROM flights WHERE flight_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, flightId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting flight: " + e.getMessage());
            return false;
        }
    }
    
    private Flight mapResultSetToFlight(ResultSet rs) throws SQLException {
        Flight flight = new Flight();
        flight.setFlightId(rs.getInt("flight_id"));
        flight.setFlightNumber(rs.getString("flight_number"));
        flight.setAircraftId(rs.getInt("aircraft_id"));
        flight.setOrigin(rs.getString("origin"));
        flight.setDestination(rs.getString("destination"));
        flight.setScheduledDeparture(rs.getTimestamp("scheduled_departure"));
        flight.setScheduledArrival(rs.getTimestamp("scheduled_arrival"));
        int gateId = rs.getInt("gate_id");
        flight.setGateId(rs.wasNull() ? null : gateId);
        flight.setStatus(rs.getString("status"));
        flight.setCreatedAt(rs.getTimestamp("created_at"));
        flight.setUpdatedAt(rs.getTimestamp("updated_at"));
        return flight;
    }
}

