package com.airportmanagement.dao;

import com.airportmanagement.model.Baggage;
import java.util.List;

public interface BaggageDAO {
    Baggage create(Baggage baggage);
    Baggage findById(int baggageId);
    Baggage findByBaggageTag(String baggageTag);
    List<Baggage> findByBookingId(int bookingId);
    List<Baggage> findAll();
    boolean update(Baggage baggage);
    boolean updateStatus(int baggageId, String status);
    boolean delete(int baggageId);
}

