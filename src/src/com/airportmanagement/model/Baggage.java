package com.airportmanagement.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Baggage {
    private int baggageId;
    private int bookingId;
    private String baggageTag;
    private BigDecimal weightKg;
    private String status;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    public Baggage() {}
    
    public Baggage(int bookingId, String baggageTag, BigDecimal weightKg, String status) {
        this.bookingId = bookingId;
        this.baggageTag = baggageTag;
        this.weightKg = weightKg;
        this.status = status;
    }
    
    public int getBaggageId() {
        return baggageId;
    }
    
    public void setBaggageId(int baggageId) {
        this.baggageId = baggageId;
    }
    
    public int getBookingId() {
        return bookingId;
    }
    
    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }
    
    public String getBaggageTag() {
        return baggageTag;
    }
    
    public void setBaggageTag(String baggageTag) {
        this.baggageTag = baggageTag;
    }
    
    public BigDecimal getWeightKg() {
        return weightKg;
    }
    
    public void setWeightKg(BigDecimal weightKg) {
        this.weightKg = weightKg;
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
        return "Baggage{" +
                "baggageId=" + baggageId +
                ", bookingId=" + bookingId +
                ", baggageTag='" + baggageTag + '\'' +
                ", weightKg=" + weightKg +
                ", status='" + status + '\'' +
                '}';
    }
}

