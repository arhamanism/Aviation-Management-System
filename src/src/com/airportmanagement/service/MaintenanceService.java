package com.airportmanagement.service;

import com.airportmanagement.dao.AircraftDAO;
import com.airportmanagement.dao.MaintenanceDAO;
import com.airportmanagement.dao.impl.AircraftDAOImpl;
import com.airportmanagement.dao.impl.MaintenanceDAOImpl;
import com.airportmanagement.model.Maintenance;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

public class MaintenanceService {
    private MaintenanceDAO maintenanceDAO;
    private AircraftDAO aircraftDAO;
    
    public MaintenanceService() {
        this.maintenanceDAO = new MaintenanceDAOImpl();
        this.aircraftDAO = new AircraftDAOImpl();
    }
    
    public Maintenance scheduleMaintenance(int aircraftId, String maintenanceType,
                                          Timestamp scheduledDate, String description, BigDecimal cost) {
        if (aircraftDAO.findById(aircraftId) == null) {
            System.err.println("Aircraft not found");
            return null;
        }
        
        Maintenance maintenance = new Maintenance(aircraftId, maintenanceType, scheduledDate,
                "SCHEDULED", description, cost);
        return maintenanceDAO.create(maintenance);
    }
    
    public boolean completeMaintenance(int maintenanceId, Timestamp completionDate) {
        Maintenance maintenance = maintenanceDAO.findById(maintenanceId);
        if (maintenance == null) {
            System.err.println("Maintenance not found");
            return false;
        }
        maintenance.setStatus("COMPLETED");
        maintenance.setCompletionDate(completionDate);
        return maintenanceDAO.update(maintenance);
    }
    
    public List<Maintenance> getMaintenanceSchedule(int aircraftId) {
        return maintenanceDAO.findByAircraftId(aircraftId);
    }
    
    public Maintenance getMaintenanceById(int maintenanceId) {
        return maintenanceDAO.findById(maintenanceId);
    }
    
    public List<Maintenance> getAllMaintenance() {
        return maintenanceDAO.findAll();
    }
}

