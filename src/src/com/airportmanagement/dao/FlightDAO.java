package com.airportmanagement.dao;

import com.airportmanagement.model.Flight;
import java.sql.Timestamp;
import java.util.List;

public interface FlightDAO {
    Flight create(Flight flight);
    Flight findById(int flightId);
    Flight findByFlightNumber(String flightNumber);
    List<Flight> findAll();
    List<Flight> findByDate(Timestamp date);
    List<Flight> findByStatus(String status);
    List<Flight> searchFlights(String origin, String destination, Timestamp date);
    boolean update(Flight flight);
    boolean delete(int flightId);
}

