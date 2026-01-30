package com.airportmanagement.model;

import java.sql.Timestamp;

public class Gate {
    private int gateId;
    private String gateNumber;
    private int terminalId;
    private String status;
    private Timestamp createdAt;
    
    public Gate() {}
    
    public Gate(String gateNumber, int terminalId, String status) {
        this.gateNumber = gateNumber;
        this.terminalId = terminalId;
        this.status = status;
    }
    
    public int getGateId() {
        return gateId;
    }
    
    public void setGateId(int gateId) {
        this.gateId = gateId;
    }
    
    public String getGateNumber() {
        return gateNumber;
    }
    
    public void setGateNumber(String gateNumber) {
        this.gateNumber = gateNumber;
    }
    
    public int getTerminalId() {
        return terminalId;
    }
    
    public void setTerminalId(int terminalId) {
        this.terminalId = terminalId;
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
        return "Gate{" +
                "gateId=" + gateId +
                ", gateNumber='" + gateNumber + '\'' +
                ", terminalId=" + terminalId +
                ", status='" + status + '\'' +
                '}';
    }
}

