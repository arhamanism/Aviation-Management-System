package com.airportmanagement.model;

import java.sql.Timestamp;

public class FlightStatus {
    private int statusId;
    private int flightId;
    private String status;
    private Timestamp actualDeparture;
    private Timestamp actualArrival;
    private String delayReason;
    private Timestamp updatedAt;
    
    public FlightStatus() {}
    
    public FlightStatus(int flightId, String status, Timestamp actualDeparture,
                       Timestamp actualArrival, String delayReason) {
        this.flightId = flightId;
        this.status = status;
        this.actualDeparture = actualDeparture;
        this.actualArrival = actualArrival;
        this.delayReason = delayReason;
    }
    
    public int getStatusId() {
        return statusId;
    }
    
    public void setStatusId(int statusId) {
        this.statusId = statusId;
    }
    
    public int getFlightId() {
        return flightId;
    }
    
    public void setFlightId(int flightId) {
        this.flightId = flightId;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public Timestamp getActualDeparture() {
        return actualDeparture;
    }
    
    public void setActualDeparture(Timestamp actualDeparture) {
        this.actualDeparture = actualDeparture;
    }
    
    public Timestamp getActualArrival() {
        return actualArrival;
    }
    
    public void setActualArrival(Timestamp actualArrival) {
        this.actualArrival = actualArrival;
    }
    
    public String getDelayReason() {
        return delayReason;
    }
    
    public void setDelayReason(String delayReason) {
        this.delayReason = delayReason;
    }
    
    public Timestamp getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    @Override
    public String toString() {
        return "FlightStatus{" +
                "statusId=" + statusId +
                ", flightId=" + flightId +
                ", status='" + status + '\'' +
                ", actualDeparture=" + actualDeparture +
                ", actualArrival=" + actualArrival +
                ", delayReason='" + delayReason + '\'' +
                '}';
    }
}

