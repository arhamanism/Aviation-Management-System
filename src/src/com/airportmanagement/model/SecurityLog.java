package com.airportmanagement.model;

import java.sql.Timestamp;

public class SecurityLog {
    private int logId;
    private Integer passengerId;
    private Integer staffId;
    private String clearanceType;
    private String clearanceStatus;
    private Timestamp securityCheckTime;
    private String notes;
    
    public SecurityLog() {}
    
    public SecurityLog(Integer passengerId, Integer staffId, String clearanceType,
                      String clearanceStatus, String notes) {
        this.passengerId = passengerId;
        this.staffId = staffId;
        this.clearanceType = clearanceType;
        this.clearanceStatus = clearanceStatus;
        this.notes = notes;
    }
    
    public int getLogId() {
        return logId;
    }
    
    public void setLogId(int logId) {
        this.logId = logId;
    }
    
    public Integer getPassengerId() {
        return passengerId;
    }
    
    public void setPassengerId(Integer passengerId) {
        this.passengerId = passengerId;
    }
    
    public Integer getStaffId() {
        return staffId;
    }
    
    public void setStaffId(Integer staffId) {
        this.staffId = staffId;
    }
    
    public String getClearanceType() {
        return clearanceType;
    }
    
    public void setClearanceType(String clearanceType) {
        this.clearanceType = clearanceType;
    }
    
    public String getClearanceStatus() {
        return clearanceStatus;
    }
    
    public void setClearanceStatus(String clearanceStatus) {
        this.clearanceStatus = clearanceStatus;
    }
    
    public Timestamp getSecurityCheckTime() {
        return securityCheckTime;
    }
    
    public void setSecurityCheckTime(Timestamp securityCheckTime) {
        this.securityCheckTime = securityCheckTime;
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
    }
    
    @Override
    public String toString() {
        return "SecurityLog{" +
                "logId=" + logId +
                ", passengerId=" + passengerId +
                ", staffId=" + staffId +
                ", clearanceType='" + clearanceType + '\'' +
                ", clearanceStatus='" + clearanceStatus + '\'' +
                ", securityCheckTime=" + securityCheckTime +
                '}';
    }
}

