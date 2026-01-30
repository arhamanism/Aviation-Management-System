package com.airportmanagement.model;

import java.sql.Timestamp;

public class Terminal {
    private int terminalId;
    private String terminalName;
    private int capacity;
    private String status;
    private Timestamp createdAt;
    
    public Terminal() {}
    
    public Terminal(String terminalName, int capacity, String status) {
        this.terminalName = terminalName;
        this.capacity = capacity;
        this.status = status;
    }
    
    public int getTerminalId() {
        return terminalId;
    }
    
    public void setTerminalId(int terminalId) {
        this.terminalId = terminalId;
    }
    
    public String getTerminalName() {
        return terminalName;
    }
    
    public void setTerminalName(String terminalName) {
        this.terminalName = terminalName;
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
    
    @Override
    public String toString() {
        return "Terminal{" +
                "terminalId=" + terminalId +
                ", terminalName='" + terminalName + '\'' +
                ", capacity=" + capacity +
                ", status='" + status + '\'' +
                '}';
    }
}

