package com.airportmanagement.service;

import com.airportmanagement.dao.FlightDAO;
import com.airportmanagement.dao.RunwayScheduleDAO;
import com.airportmanagement.dao.impl.FlightDAOImpl;
import com.airportmanagement.dao.impl.RunwayScheduleDAOImpl;
import com.airportmanagement.model.RunwaySchedule;

import java.sql.Timestamp;
import java.util.List;

public class RunwayScheduleService {
    private RunwayScheduleDAO runwayScheduleDAO;
    private FlightDAO flightDAO;
    
    public RunwayScheduleService() {
        this.runwayScheduleDAO = new RunwayScheduleDAOImpl();
        this.flightDAO = new FlightDAOImpl();
    }
    
    public RunwaySchedule scheduleRunway(int flightId, String runwayNumber, Timestamp scheduledTime) {
        if (flightDAO.findById(flightId) == null) {
            System.err.println("Flight not found");
            return null;
        }
        
        RunwaySchedule schedule = new RunwaySchedule(flightId, runwayNumber, scheduledTime, "SCHEDULED");
        return runwayScheduleDAO.create(schedule);
    }
    
    public boolean updateSchedule(RunwaySchedule schedule) {
        return runwayScheduleDAO.update(schedule);
    }
    
    public List<RunwaySchedule> getRunwaySchedule(int flightId) {
        return runwayScheduleDAO.findByFlightId(flightId);
    }
    
    public List<RunwaySchedule> getRunwayScheduleByRunway(String runwayNumber) {
        return runwayScheduleDAO.findByRunwayNumber(runwayNumber);
    }
    
    public RunwaySchedule getScheduleById(int scheduleId) {
        return runwayScheduleDAO.findById(scheduleId);
    }
}

