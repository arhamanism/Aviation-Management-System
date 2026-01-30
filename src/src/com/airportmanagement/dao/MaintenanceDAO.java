package com.airportmanagement.dao;

import com.airportmanagement.model.Maintenance;
import java.util.List;

public interface MaintenanceDAO {
    Maintenance create(Maintenance maintenance);
    Maintenance findById(int maintenanceId);
    List<Maintenance> findAll();
    List<Maintenance> findByAircraftId(int aircraftId);
    boolean update(Maintenance maintenance);
    boolean delete(int maintenanceId);
}

