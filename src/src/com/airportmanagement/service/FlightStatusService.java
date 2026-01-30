package com.airportmanagement.service;

import com.airportmanagement.dao.FlightDAO;
import com.airportmanagement.dao.FlightStatusDAO;
import com.airportmanagement.dao.impl.FlightDAOImpl;
import com.airportmanagement.dao.impl.FlightStatusDAOImpl;
import com.airportmanagement.model.FlightStatus;

import java.sql.Timestamp;

public class FlightStatusService {
    private FlightStatusDAO flightStatusDAO;
    private FlightDAO flightDAO;
    
    public FlightStatusService() {
        this.flightStatusDAO = new FlightStatusDAOImpl();
        this.flightDAO = new FlightDAOImpl();
    }
    
    public FlightStatus updateFlightStatus(int flightId, String status, Timestamp actualDeparture,
                                          Timestamp actualArrival, String delayReason) {
        if (flightDAO.findById(flightId) == null) {
            System.err.println("Flight not found");
            return null;
        }
        
        FlightStatus flightStatus = flightStatusDAO.findByFlightId(flightId);
        if (flightStatus == null) {
            flightStatus = new FlightStatus(flightId, status, actualDeparture, actualArrival, delayReason);
            return flightStatusDAO.create(flightStatus);
        } else {
            flightStatus.setStatus(status);
            flightStatus.setActualDeparture(actualDeparture);
            flightStatus.setActualArrival(actualArrival);
            flightStatus.setDelayReason(delayReason);
            return flightStatusDAO.update(flightStatus) ? flightStatus : null;
        }
    }
    
    public FlightStatus getFlightStatus(int flightId) {
        return flightStatusDAO.findByFlightId(flightId);
    }
}

