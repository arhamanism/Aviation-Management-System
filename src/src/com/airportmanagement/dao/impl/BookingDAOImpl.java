package com.airportmanagement.dao.impl;

import com.airportmanagement.dao.BookingDAO;
import com.airportmanagement.model.Booking;
import com.airportmanagement.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAOImpl implements BookingDAO {
    
    @Override
    public Booking create(Booking booking) {
        String sql = "INSERT INTO bookings (passenger_id, flight_id, seat_number, booking_status, ticket_price) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, booking.getPassengerId());
            pstmt.setInt(2, booking.getFlightId());
            pstmt.setString(3, booking.getSeatNumber());
            pstmt.setString(4, booking.getBookingStatus());
            pstmt.setBigDecimal(5, booking.getTicketPrice());
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating booking failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    booking.setBookingId(generatedKeys.getInt(1));
                }
            }
            return booking;
        } catch (SQLException e) {
            System.err.println("Error creating booking: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public Booking findById(int bookingId) {
        String sql = "SELECT * FROM bookings WHERE booking_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, bookingId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToBooking(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error finding booking: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<Booking> findByPassengerId(int passengerId) {
        List<Booking> bookingList = new ArrayList<>();
        String sql = "SELECT * FROM bookings WHERE passenger_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, passengerId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                bookingList.add(mapResultSetToBooking(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding bookings by passenger: " + e.getMessage());
        }
        return bookingList;
    }
    
    @Override
    public List<Booking> findByFlightId(int flightId) {
        List<Booking> bookingList = new ArrayList<>();
        String sql = "SELECT * FROM bookings WHERE flight_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, flightId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                bookingList.add(mapResultSetToBooking(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding bookings by flight: " + e.getMessage());
        }
        return bookingList;
    }
    
    @Override
    public List<Booking> findAll() {
        List<Booking> bookingList = new ArrayList<>();
        String sql = "SELECT * FROM bookings";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                bookingList.add(mapResultSetToBooking(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding all bookings: " + e.getMessage());
        }
        return bookingList;
    }
    
    @Override
    public boolean update(Booking booking) {
        String sql = "UPDATE bookings SET passenger_id = ?, flight_id = ?, seat_number = ?, booking_status = ?, ticket_price = ? WHERE booking_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, booking.getPassengerId());
            pstmt.setInt(2, booking.getFlightId());
            pstmt.setString(3, booking.getSeatNumber());
            pstmt.setString(4, booking.getBookingStatus());
            pstmt.setBigDecimal(5, booking.getTicketPrice());
            pstmt.setInt(6, booking.getBookingId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating booking: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean delete(int bookingId) {
        String sql = "DELETE FROM bookings WHERE booking_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, bookingId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting booking: " + e.getMessage());
            return false;
        }
    }
    
    private Booking mapResultSetToBooking(ResultSet rs) throws SQLException {
        Booking booking = new Booking();
        booking.setBookingId(rs.getInt("booking_id"));
        booking.setPassengerId(rs.getInt("passenger_id"));
        booking.setFlightId(rs.getInt("flight_id"));
        booking.setSeatNumber(rs.getString("seat_number"));
        booking.setBookingDate(rs.getTimestamp("booking_date"));
        booking.setBookingStatus(rs.getString("booking_status"));
        booking.setTicketPrice(rs.getBigDecimal("ticket_price"));
        return booking;
    }
}

