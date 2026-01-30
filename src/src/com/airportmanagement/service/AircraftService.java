package com.airportmanagement.service;

import com.airportmanagement.dao.AircraftDAO;
import com.airportmanagement.dao.impl.AircraftDAOImpl;
import com.airportmanagement.model.Aircraft;

import java.util.List;

public class AircraftService {
    private AircraftDAO aircraftDAO;
    
    public AircraftService() {
        this.aircraftDAO = new AircraftDAOImpl();
    }
    
    public Aircraft createAircraft(String registrationNumber, String model, int capacity, String status) {
        Aircraft aircraft = new Aircraft(registrationNumber, model, capacity, status);
        return aircraftDAO.create(aircraft);
    }
    
    public Aircraft updateAircraft(Aircraft aircraft) {
        return aircraftDAO.update(aircraft) ? aircraft : null;
    }
    
    public boolean deleteAircraft(int aircraftId) {
        return aircraftDAO.delete(aircraftId);
    }
    
    public Aircraft getAircraftById(int aircraftId) {
        return aircraftDAO.findById(aircraftId);
    }
    
    public List<Aircraft> getAllAircraft() {
        return aircraftDAO.findAll();
    }
}

