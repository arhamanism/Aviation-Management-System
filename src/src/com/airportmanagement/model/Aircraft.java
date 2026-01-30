package com.airportmanagement.model;

import java.sql.Timestamp;

public class Aircraft {
    private int aircraftId;
    private String registrationNumber;
    private String model;
    private int capacity;
    private String status;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    public Aircraft() {}
    
    public Aircraft(String registrationNumber, String model, int capacity, String status) {
        this.registrationNumber = registrationNumber;
        this.model = model;
        this.capacity = capacity;
        this.status = status;
    }
    
    public int getAircraftId() {
        return aircraftId;
    }
    
    public void setAircraftId(int aircraftId) {
        this.aircraftId = aircraftId;
    }
    
    public String getRegistrationNumber() {
        return registrationNumber;
    }
    
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }
    
    public String getModel() {
        return model;
    }
    
    public void setModel(String model) {
        this.model = model;
    }
    
    public int getCapacity() {
        return capacity;
    }
    
    public void setCapacity(int capacity) {
        this.capacity = capacity;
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
        return "Aircraft{" +
                "aircraftId=" + aircraftId +
                ", registrationNumber='" + registrationNumber + '\'' +
                ", model='" + model + '\'' +
                ", capacity=" + capacity +
                ", status='" + status + '\'' +
                '}';
    }
}

