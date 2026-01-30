package com.airportmanagement.service;

import com.airportmanagement.dao.BaggageDAO;
import com.airportmanagement.dao.BookingDAO;
import com.airportmanagement.dao.impl.BaggageDAOImpl;
import com.airportmanagement.dao.impl.BookingDAOImpl;
import com.airportmanagement.model.Baggage;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class BaggageService {
    private BaggageDAO baggageDAO;
    private BookingDAO bookingDAO;
    
    public BaggageService() {
        this.baggageDAO = new BaggageDAOImpl();
        this.bookingDAO = new BookingDAOImpl();
    }
    
    public Baggage registerBaggage(int bookingId, BigDecimal weightKg) {
        if (bookingDAO.findById(bookingId) == null) {
            System.err.println("Booking not found");
            return null;
        }
        
        String baggageTag = generateBaggageTag();
        Baggage baggage = new Baggage(bookingId, baggageTag, weightKg, "CHECKED_IN");
        return baggageDAO.create(baggage);
    }
    
    public boolean updateBaggageStatus(int baggageId, String status) {
        if (baggageDAO.findById(baggageId) == null) {
            System.err.println("Baggage not found");
            return false;
        }
        return baggageDAO.updateStatus(baggageId, status);
    }
    
    public Baggage trackBaggage(String baggageTag) {
        return baggageDAO.findByBaggageTag(baggageTag);
    }
    
    public Baggage getBaggageById(int baggageId) {
        return baggageDAO.findById(baggageId);
    }
    
    public List<Baggage> getBaggageByBooking(int bookingId) {
        return baggageDAO.findByBookingId(bookingId);
    }
    
    private String generateBaggageTag() {
        return "BG" + UUID.randomUUID().toString().substring(0, 10).toUpperCase();
    }
}

