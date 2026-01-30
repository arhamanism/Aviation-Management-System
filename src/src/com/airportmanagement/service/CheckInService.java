package com.airportmanagement.service;

import com.airportmanagement.dao.BookingDAO;
import com.airportmanagement.dao.CheckInDAO;
import com.airportmanagement.dao.impl.BookingDAOImpl;
import com.airportmanagement.dao.impl.CheckInDAOImpl;
import com.airportmanagement.model.CheckIn;

import java.util.UUID;

public class CheckInService {
    private CheckInDAO checkInDAO;
    private BookingDAO bookingDAO;
    
    public CheckInService() {
        this.checkInDAO = new CheckInDAOImpl();
        this.bookingDAO = new BookingDAOImpl();
    }
    
    public CheckIn checkInPassenger(int bookingId, String seatAssigned) {
        if (bookingDAO.findById(bookingId) == null) {
            System.err.println("Booking not found");
            return null;
        }
        if (checkInDAO.findByBookingId(bookingId) != null) {
            System.err.println("Passenger already checked in");
            return null;
        }
        
        String boardingPassNumber = generateBoardingPassNumber();
        CheckIn checkIn = new CheckIn(bookingId, seatAssigned, boardingPassNumber, "CHECKED_IN");
        return checkInDAO.create(checkIn);
    }
    
    public CheckIn assignSeat(int checkInId, String seatNumber) {
        CheckIn checkIn = checkInDAO.findById(checkInId);
        if (checkIn == null) {
            System.err.println("Check-in not found");
            return null;
        }
        checkIn.setSeatAssigned(seatNumber);
        return checkInDAO.update(checkIn) ? checkIn : null;
    }
    
    public String generateBoardingPassNumber() {
        return "BP" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    
    public CheckIn getCheckInByBooking(int bookingId) {
        return checkInDAO.findByBookingId(bookingId);
    }
    
    public CheckIn getCheckInById(int checkInId) {
        return checkInDAO.findById(checkInId);
    }
    
    public CheckIn onlineCheckIn(int bookingId, String seatNumber) {
        if (bookingDAO.findById(bookingId) == null) {
            System.err.println("Booking not found");
            return null;
        }
        if (checkInDAO.findByBookingId(bookingId) != null) {
            System.err.println("Passenger already checked in");
            return null;
        }
        
        String boardingPassNumber = generateBoardingPassNumber();
        CheckIn checkIn = new CheckIn(bookingId, seatNumber, boardingPassNumber, "CHECKED_IN");
        CheckIn created = checkInDAO.create(checkIn);
        if (created != null) {
            System.out.println("Online check-in successful. Boarding Pass: " + boardingPassNumber);
        }
        return created;
    }
}

