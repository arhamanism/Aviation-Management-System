package com.airportmanagement.service;

import com.airportmanagement.dao.BookingDAO;
import com.airportmanagement.dao.FlightDAO;
import com.airportmanagement.dao.PassengerDAO;
import com.airportmanagement.dao.impl.BookingDAOImpl;
import com.airportmanagement.dao.impl.FlightDAOImpl;
import com.airportmanagement.dao.impl.PassengerDAOImpl;
import com.airportmanagement.model.Booking;

import java.math.BigDecimal;
import java.util.List;

public class BookingService {
    private BookingDAO bookingDAO;
    private PassengerDAO passengerDAO;
    private FlightDAO flightDAO;
    
    public BookingService() {
        this.bookingDAO = new BookingDAOImpl();
        this.passengerDAO = new PassengerDAOImpl();
        this.flightDAO = new FlightDAOImpl();
    }
    
    public Booking createBooking(int passengerId, int flightId, String seatNumber, BigDecimal ticketPrice) {
        if (passengerDAO.findById(passengerId) == null) {
            System.err.println("Passenger not found");
            return null;
        }
        if (flightDAO.findById(flightId) == null) {
            System.err.println("Flight not found");
            return null;
        }
        
        Booking booking = new Booking(passengerId, flightId, seatNumber, "CONFIRMED", ticketPrice);
        return bookingDAO.create(booking);
    }
    
    public boolean cancelBooking(int bookingId) {
        Booking booking = bookingDAO.findById(bookingId);
        if (booking == null) {
            System.err.println("Booking not found");
            return false;
        }
        booking.setBookingStatus("CANCELLED");
        return bookingDAO.update(booking);
    }
    
    public Booking getBookingById(int bookingId) {
        return bookingDAO.findById(bookingId);
    }
    
    public List<Booking> getBookingsByPassenger(int passengerId) {
        return bookingDAO.findByPassengerId(passengerId);
    }
    
    public List<Booking> getBookingsByFlight(int flightId) {
        return bookingDAO.findByFlightId(flightId);
    }
    
    public List<Booking> getAllBookings() {
        return bookingDAO.findAll();
    }
}

