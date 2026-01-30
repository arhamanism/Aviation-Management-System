package com.airportmanagement.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Maintenance {
    private int maintenanceId;
    private int aircraftId;
    private String maintenanceType;
    private Timestamp scheduledDate;
    private Timestamp completionDate;
    private String status;
    private String description;
    private BigDecimal cost;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    public Maintenance() {}
    
    public Maintenance(int aircraftId, String maintenanceType, Timestamp scheduledDate,
                      String status, String description, BigDecimal cost) {
        this.aircraftId = aircraftId;
        this.maintenanceType = maintenanceType;
        this.scheduledDate = scheduledDate;
        this.status = status;
        this.description = description;
        this.cost = cost;
    }
    
    public int getMaintenanceId() {
        return maintenanceId;
    }
    
    public void setMaintenanceId(int maintenanceId) {
        this.maintenanceId = maintenanceId;
    }
    
    public int getAircraftId() {
        return aircraftId;
    }
    
    public void setAircraftId(int aircraftId) {
        this.aircraftId = aircraftId;
    }
    
    public String getMaintenanceType() {
        return maintenanceType;
    }
    
    public void setMaintenanceType(String maintenanceType) {
        this.maintenanceType = maintenanceType;
    }
    
    public Timestamp getScheduledDate() {
        return scheduledDate;
    }
    
    public void setScheduledDate(Timestamp scheduledDate) {
        this.scheduledDate = scheduledDate;
    }
    
    public Timestamp getCompletionDate() {
        return completionDate;
    }
    
    public void setCompletionDate(Timestamp completionDate) {
        this.completionDate = completionDate;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public BigDecimal getCost() {
        return cost;
    }
    
    public void setCost(BigDecimal cost) {
        this.cost = cost;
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
        return "Maintenance{" +
                "maintenanceId=" + maintenanceId +
                ", aircraftId=" + aircraftId +
                ", maintenanceType='" + maintenanceType + '\'' +
                ", scheduledDate=" + scheduledDate +
                ", status='" + status + '\'' +
                ", cost=" + cost +
                '}';
    }
}

