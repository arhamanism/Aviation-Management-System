package com.airportmanagement.dao;

import com.airportmanagement.model.RunwaySchedule;
import java.sql.Timestamp;
import java.util.List;

public interface RunwayScheduleDAO {
    RunwaySchedule create(RunwaySchedule schedule);
    RunwaySchedule findById(int scheduleId);
    List<RunwaySchedule> findByFlightId(int flightId);
    List<RunwaySchedule> findByRunwayNumber(String runwayNumber);
    List<RunwaySchedule> findAll();
    boolean update(RunwaySchedule schedule);
    boolean delete(int scheduleId);
}

