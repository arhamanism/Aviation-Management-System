package com.airportmanagement.dao.impl;

import com.airportmanagement.dao.BaggageDAO;
import com.airportmanagement.model.Baggage;
import com.airportmanagement.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BaggageDAOImpl implements BaggageDAO {
    
    @Override
    public Baggage create(Baggage baggage) {
        String sql = "INSERT INTO baggage (booking_id, baggage_tag, weight_kg, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, baggage.getBookingId());
            pstmt.setString(2, baggage.getBaggageTag());
            pstmt.setBigDecimal(3, baggage.getWeightKg());
            pstmt.setString(4, baggage.getStatus());
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating baggage failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    baggage.setBaggageId(generatedKeys.getInt(1));
                }
            }
            return baggage;
        } catch (SQLException e) {
            System.err.println("Error creating baggage: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public Baggage findById(int baggageId) {
        String sql = "SELECT * FROM baggage WHERE baggage_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, baggageId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToBaggage(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error finding baggage: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public Baggage findByBaggageTag(String baggageTag) {
        String sql = "SELECT * FROM baggage WHERE baggage_tag = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, baggageTag);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToBaggage(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error finding baggage by tag: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<Baggage> findByBookingId(int bookingId) {
        List<Baggage> baggageList = new ArrayList<>();
        String sql = "SELECT * FROM baggage WHERE booking_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, bookingId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                baggageList.add(mapResultSetToBaggage(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding baggage by booking: " + e.getMessage());
        }
        return baggageList;
    }
    
    @Override
    public List<Baggage> findAll() {
        List<Baggage> baggageList = new ArrayList<>();
        String sql = "SELECT * FROM baggage";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                baggageList.add(mapResultSetToBaggage(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding all baggage: " + e.getMessage());
        }
        return baggageList;
    }
    
    @Override
    public boolean update(Baggage baggage) {
        String sql = "UPDATE baggage SET booking_id = ?, baggage_tag = ?, weight_kg = ?, status = ? WHERE baggage_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, baggage.getBookingId());
            pstmt.setString(2, baggage.getBaggageTag());
            pstmt.setBigDecimal(3, baggage.getWeightKg());
            pstmt.setString(4, baggage.getStatus());
            pstmt.setInt(5, baggage.getBaggageId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating baggage: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean updateStatus(int baggageId, String status) {
        String sql = "UPDATE baggage SET status = ? WHERE baggage_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, status);
            pstmt.setInt(2, baggageId);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating baggage status: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean delete(int baggageId) {
        String sql = "DELETE FROM baggage WHERE baggage_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, baggageId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting baggage: " + e.getMessage());
            return false;
        }
    }
    
    private Baggage mapResultSetToBaggage(ResultSet rs) throws SQLException {
        Baggage baggage = new Baggage();
        baggage.setBaggageId(rs.getInt("baggage_id"));
        baggage.setBookingId(rs.getInt("booking_id"));
        baggage.setBaggageTag(rs.getString("baggage_tag"));
        baggage.setWeightKg(rs.getBigDecimal("weight_kg"));
        baggage.setStatus(rs.getString("status"));
        baggage.setCreatedAt(rs.getTimestamp("created_at"));
        baggage.setUpdatedAt(rs.getTimestamp("updated_at"));
        return baggage;
    }
}

