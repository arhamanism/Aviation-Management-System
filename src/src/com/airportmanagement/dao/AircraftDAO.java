package com.airportmanagement.dao;

import com.airportmanagement.model.Aircraft;
import java.util.List;

public interface AircraftDAO {
    Aircraft create(Aircraft aircraft);
    Aircraft findById(int aircraftId);
    List<Aircraft> findAll();
    boolean update(Aircraft aircraft);
    boolean delete(int aircraftId);
}

