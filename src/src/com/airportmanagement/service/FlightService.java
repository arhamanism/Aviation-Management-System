package com.airportmanagement.service;

import com.airportmanagement.dao.AircraftDAO;
import com.airportmanagement.dao.FlightDAO;
import com.airportmanagement.dao.GateDAO;
import com.airportmanagement.dao.impl.AircraftDAOImpl;
import com.airportmanagement.dao.impl.FlightDAOImpl;
import com.airportmanagement.dao.impl.GateDAOImpl;
import com.airportmanagement.model.Flight;

import java.sql.Timestamp;
import java.util.List;

public class FlightService {
    private FlightDAO flightDAO;
    private AircraftDAO aircraftDAO;
    private GateDAO gateDAO;
    
    public FlightService() {
        this.flightDAO = new FlightDAOImpl();
        this.aircraftDAO = new AircraftDAOImpl();
        this.gateDAO = new GateDAOImpl();
    }
    
    public Flight createFlight(Flight flight) {
        if (aircraftDAO.findById(flight.getAircraftId()) == null) {
            System.err.println("Aircraft not found");
            return null;
        }
        if (flight.getGateId() != null && gateDAO.findById(flight.getGateId()) == null) {
            System.err.println("Gate not found");
            return null;
        }
        return flightDAO.create(flight);
    }
    
    public Flight updateFlight(Flight flight) {
        if (flightDAO.findById(flight.getFlightId()) == null) {
            System.err.println("Flight not found");
            return null;
        }
        if (aircraftDAO.findById(flight.getAircraftId()) == null) {
            System.err.println("Aircraft not found");
            return null;
        }
        if (flight.getGateId() != null && gateDAO.findById(flight.getGateId()) == null) {
            System.err.println("Gate not found");
            return null;
        }
        return flightDAO.update(flight) ? flight : null;
    }
    
    public boolean cancelFlight(int flightId) {
        Flight flight = flightDAO.findById(flightId);
        if (flight == null) {
            System.err.println("Flight not found");
            return false;
        }
        flight.setStatus("CANCELLED");
        return flightDAO.update(flight);
    }
    
    public Flight getFlightById(int flightId) {
        return flightDAO.findById(flightId);
    }
    
    public Flight getFlightByNumber(String flightNumber) {
        return flightDAO.findByFlightNumber(flightNumber);
    }
    
    public List<Flight> getAllFlights() {
        return flightDAO.findAll();
    }
    
    public List<Flight> getFlightsByDate(Timestamp date) {
        return flightDAO.findByDate(date);
    }
    
    public List<Flight> getFlightsByStatus(String status) {
        return flightDAO.findByStatus(status);
    }
    
    public List<Flight> searchFlights(String origin, String destination, Timestamp date) {
        return flightDAO.searchFlights(origin, destination, date);
    }
}

