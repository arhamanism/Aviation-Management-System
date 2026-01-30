package com.airportmanagement.dao.impl;

import com.airportmanagement.dao.PassengerDAO;
import com.airportmanagement.model.Passenger;
import com.airportmanagement.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PassengerDAOImpl implements PassengerDAO {
    
    @Override
    public Passenger create(Passenger passenger) {
        String sql = "INSERT INTO passengers (first_name, last_name, email, phone, passport_number, date_of_birth) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, passenger.getFirstName());
            pstmt.setString(2, passenger.getLastName());
            pstmt.setString(3, passenger.getEmail());
            pstmt.setString(4, passenger.getPhone());
            pstmt.setString(5, passenger.getPassportNumber());
            if (passenger.getDateOfBirth() != null) {
                pstmt.setDate(6, passenger.getDateOfBirth());
            } else {
                pstmt.setNull(6, Types.DATE);
            }
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating passenger failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    passenger.setPassengerId(generatedKeys.getInt(1));
                }
            }
            return passenger;
        } catch (SQLException e) {
            System.err.println("Error creating passenger: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public Passenger findById(int passengerId) {
        String sql = "SELECT * FROM passengers WHERE passenger_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, passengerId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToPassenger(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error finding passenger: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public Passenger findByEmail(String email) {
        String sql = "SELECT * FROM passengers WHERE email = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToPassenger(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error finding passenger by email: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<Passenger> findAll() {
        List<Passenger> passengerList = new ArrayList<>();
        String sql = "SELECT * FROM passengers";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                passengerList.add(mapResultSetToPassenger(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding all passengers: " + e.getMessage());
        }
        return passengerList;
    }
    
    @Override
    public boolean update(Passenger passenger) {
        String sql = "UPDATE passengers SET first_name = ?, last_name = ?, email = ?, phone = ?, passport_number = ?, date_of_birth = ? WHERE passenger_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, passenger.getFirstName());
            pstmt.setString(2, passenger.getLastName());
            pstmt.setString(3, passenger.getEmail());
            pstmt.setString(4, passenger.getPhone());
            pstmt.setString(5, passenger.getPassportNumber());
            if (passenger.getDateOfBirth() != null) {
                pstmt.setDate(6, passenger.getDateOfBirth());
            } else {
                pstmt.setNull(6, Types.DATE);
            }
            pstmt.setInt(7, passenger.getPassengerId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating passenger: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean delete(int passengerId) {
        String sql = "DELETE FROM passengers WHERE passenger_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, passengerId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting passenger: " + e.getMessage());
            return false;
        }
    }
    
    private Passenger mapResultSetToPassenger(ResultSet rs) throws SQLException {
        Passenger passenger = new Passenger();
        passenger.setPassengerId(rs.getInt("passenger_id"));
        passenger.setFirstName(rs.getString("first_name"));
        passenger.setLastName(rs.getString("last_name"));
        passenger.setEmail(rs.getString("email"));
        passenger.setPhone(rs.getString("phone"));
        passenger.setPassportNumber(rs.getString("passport_number"));
        passenger.setDateOfBirth(rs.getDate("date_of_birth"));
        passenger.setCreatedAt(rs.getTimestamp("created_at"));
        passenger.setUpdatedAt(rs.getTimestamp("updated_at"));
        return passenger;
    }
}

