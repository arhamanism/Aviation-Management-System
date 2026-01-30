package com.airportmanagement.model;

import java.sql.Timestamp;

public class Flight {
    private int flightId;
    private String flightNumber;
    private int aircraftId;
    private String origin;
    private String destination;
    private Timestamp scheduledDeparture;
    private Timestamp scheduledArrival;
    private Integer gateId;
    private String status;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    public Flight() {}
    
    public Flight(String flightNumber, int aircraftId, String origin, String destination,
                  Timestamp scheduledDeparture, Timestamp scheduledArrival, Integer gateId, String status) {
        this.flightNumber = flightNumber;
        this.aircraftId = aircraftId;
        this.origin = origin;
        this.destination = destination;
        this.scheduledDeparture = scheduledDeparture;
        this.scheduledArrival = scheduledArrival;
        this.gateId = gateId;
        this.status = status;
    }
    
    public int getFlightId() {
        return flightId;
    }
    
    public void setFlightId(int flightId) {
        this.flightId = flightId;
    }
    
    public String getFlightNumber() {
        return flightNumber;
    }
    
    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }
    
    public int getAircraftId() {
        return aircraftId;
    }
    
    public void setAircraftId(int aircraftId) {
        this.aircraftId = aircraftId;
    }
    
    public String getOrigin() {
        return origin;
    }
    
    public void setOrigin(String origin) {
        this.origin = origin;
    }
    
    public String getDestination() {
        return destination;
    }
    
    public void setDestination(String destination) {
        this.destination = destination;
    }
    
    public Timestamp getScheduledDeparture() {
        return scheduledDeparture;
    }
    
    public void setScheduledDeparture(Timestamp scheduledDeparture) {
        this.scheduledDeparture = scheduledDeparture;
    }
    
    public Timestamp getScheduledArrival() {
        return scheduledArrival;
    }
    
    public void setScheduledArrival(Timestamp scheduledArrival) {
        this.scheduledArrival = scheduledArrival;
    }
    
    public Integer getGateId() {
        return gateId;
    }
    
    public void setGateId(Integer gateId) {
        this.gateId = gateId;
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
    
    public Timestamp getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    @Override
    public String toString() {
        return "Flight{" +
                "flightId=" + flightId +
                ", flightNumber='" + flightNumber + '\'' +
                ", origin='" + origin + '\'' +
                ", destination='" + destination + '\'' +
                ", scheduledDeparture=" + scheduledDeparture +
                ", scheduledArrival=" + scheduledArrival +
                ", status='" + status + '\'' +
                '}';
    }
}

