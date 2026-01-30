package com.airportmanagement.dao;

import com.airportmanagement.model.Booking;
import java.util.List;

public interface BookingDAO {
    Booking create(Booking booking);
    Booking findById(int bookingId);
    List<Booking> findByPassengerId(int passengerId);
    List<Booking> findByFlightId(int flightId);
    List<Booking> findAll();
    boolean update(Booking booking);
    boolean delete(int bookingId);
}

