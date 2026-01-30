package com.airportmanagement.model;

import java.sql.Timestamp;

public class RunwaySchedule {
    private int scheduleId;
    private int flightId;
    private String runwayNumber;
    private Timestamp scheduledTime;
    private String status;
    private Timestamp createdAt;
    
    public RunwaySchedule() {}
    
    public RunwaySchedule(int flightId, String runwayNumber, Timestamp scheduledTime, String status) {
        this.flightId = flightId;
        this.runwayNumber = runwayNumber;
        this.scheduledTime = scheduledTime;
        this.status = status;
    }
    
    public int getScheduleId() {
        return scheduleId;
    }
    
    public void setScheduleId(int scheduleId) {
        this.scheduleId = scheduleId;
    }
    
    public int getFlightId() {
        return flightId;
    }
    
    public void setFlightId(int flightId) {
        this.flightId = flightId;
    }
    
    public String getRunwayNumber() {
        return runwayNumber;
    }
    
    public void setRunwayNumber(String runwayNumber) {
        this.runwayNumber = runwayNumber;
    }
    
    public Timestamp getScheduledTime() {
        return scheduledTime;
    }
    
    public void setScheduledTime(Timestamp scheduledTime) {
        this.scheduledTime = scheduledTime;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public Timestamp getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
    
    @Override
    public String toString() {
        return "RunwaySchedule{" +
                "scheduleId=" + scheduleId +
                ", flightId=" + flightId +
                ", runwayNumber='" + runwayNumber + '\'' +
                ", scheduledTime=" + scheduledTime +
                ", status='" + status + '\'' +
                '}';
    }
}

