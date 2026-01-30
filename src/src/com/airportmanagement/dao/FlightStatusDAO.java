package com.airportmanagement.dao;

import com.airportmanagement.model.FlightStatus;

public interface FlightStatusDAO {
    FlightStatus create(FlightStatus flightStatus);
    FlightStatus findByFlightId(int flightId);
    boolean update(FlightStatus flightStatus);
    boolean delete(int statusId);
}

