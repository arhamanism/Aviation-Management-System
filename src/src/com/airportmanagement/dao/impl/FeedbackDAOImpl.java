package com.airportmanagement.dao.impl;

import com.airportmanagement.dao.FeedbackDAO;
import com.airportmanagement.model.Feedback;
import com.airportmanagement.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FeedbackDAOImpl implements FeedbackDAO {
    
    @Override
    public Feedback create(Feedback feedback) {
        String sql = "INSERT INTO feedback (passenger_id, booking_id, rating, feedback_type, comments, status) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            if (feedback.getPassengerId() != null) {
                pstmt.setInt(1, feedback.getPassengerId());
            } else {
                pstmt.setNull(1, Types.INTEGER);
            }
            if (feedback.getBookingId() != null) {
                pstmt.setInt(2, feedback.getBookingId());
            } else {
                pstmt.setNull(2, Types.INTEGER);
            }
            if (feedback.getRating() != null) {
                pstmt.setInt(3, feedback.getRating());
            } else {
                pstmt.setNull(3, Types.INTEGER);
            }
            pstmt.setString(4, feedback.getFeedbackType());
            pstmt.setString(5, feedback.getComments());
            pstmt.setString(6, feedback.getStatus());
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating feedback failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    feedback.setFeedbackId(generatedKeys.getInt(1));
                }
            }
            return feedback;
        } catch (SQLException e) {
            System.err.println("Error creating feedback: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public Feedback findById(int feedbackId) {
        String sql = "SELECT * FROM feedback WHERE feedback_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, feedbackId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToFeedback(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error finding feedback: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<Feedback> findAll() {
        List<Feedback> feedbackList = new ArrayList<>();
        String sql = "SELECT * FROM feedback ORDER BY created_at DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                feedbackList.add(mapResultSetToFeedback(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding all feedback: " + e.getMessage());
        }
        return feedbackList;
    }
    
    @Override
    public List<Feedback> findByPassengerId(int passengerId) {
        List<Feedback> feedbackList = new ArrayList<>();
        String sql = "SELECT * FROM feedback WHERE passenger_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, passengerId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                feedbackList.add(mapResultSetToFeedback(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding feedback by passenger: " + e.getMessage());
        }
        return feedbackList;
    }
    
    @Override
    public List<Feedback> findByType(String feedbackType) {
        List<Feedback> feedbackList = new ArrayList<>();
        String sql = "SELECT * FROM feedback WHERE feedback_type = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, feedbackType);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                feedbackList.add(mapResultSetToFeedback(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding feedback by type: " + e.getMessage());
        }
        return feedbackList;
    }
    
    @Override
    public boolean update(Feedback feedback) {
        String sql = "UPDATE feedback SET passenger_id = ?, booking_id = ?, rating = ?, feedback_type = ?, comments = ?, status = ? WHERE feedback_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            if (feedback.getPassengerId() != null) {
                pstmt.setInt(1, feedback.getPassengerId());
            } else {
                pstmt.setNull(1, Types.INTEGER);
            }
            if (feedback.getBookingId() != null) {
                pstmt.setInt(2, feedback.getBookingId());
            } else {
                pstmt.setNull(2, Types.INTEGER);
            }
            if (feedback.getRating() != null) {
                pstmt.setInt(3, feedback.getRating());
            } else {
                pstmt.setNull(3, Types.INTEGER);
            }
            pstmt.setString(4, feedback.getFeedbackType());
            pstmt.setString(5, feedback.getComments());
            pstmt.setString(6, feedback.getStatus());
            pstmt.setInt(7, feedback.getFeedbackId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating feedback: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean updateStatus(int feedbackId, String status) {
        String sql = "UPDATE feedback SET status = ? WHERE feedback_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, status);
            pstmt.setInt(2, feedbackId);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating feedback status: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean delete(int feedbackId) {
        String sql = "DELETE FROM feedback WHERE feedback_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, feedbackId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting feedback: " + e.getMessage());
            return false;
        }
    }
    
    private Feedback mapResultSetToFeedback(ResultSet rs) throws SQLException {
        Feedback feedback = new Feedback();
        feedback.setFeedbackId(rs.getInt("feedback_id"));
        int passengerId = rs.getInt("passenger_id");
        feedback.setPassengerId(rs.wasNull() ? null : passengerId);
        int bookingId = rs.getInt("booking_id");
        feedback.setBookingId(rs.wasNull() ? null : bookingId);
        int rating = rs.getInt("rating");
        feedback.setRating(rs.wasNull() ? null : rating);
        feedback.setFeedbackType(rs.getString("feedback_type"));
        feedback.setComments(rs.getString("comments"));
        feedback.setStatus(rs.getString("status"));
        feedback.setCreatedAt(rs.getTimestamp("created_at"));
        feedback.setUpdatedAt(rs.getTimestamp("updated_at"));
        return feedback;
    }
}

