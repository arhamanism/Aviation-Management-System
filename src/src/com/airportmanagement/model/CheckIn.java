package com.airportmanagement.model;

import java.sql.Timestamp;

public class CheckIn {
    private int checkInId;
    private int bookingId;
    private Timestamp checkInTime;
    private String seatAssigned;
    private String boardingPassNumber;
    private String checkInStatus;
    
    public CheckIn() {}
    
    public CheckIn(int bookingId, String seatAssigned, String boardingPassNumber, String checkInStatus) {
        this.bookingId = bookingId;
        this.seatAssigned = seatAssigned;
        this.boardingPassNumber = boardingPassNumber;
        this.checkInStatus = checkInStatus;
    }
    
    public int getCheckInId() {
        return checkInId;
    }
    
    public void setCheckInId(int checkInId) {
        this.checkInId = checkInId;
    }
    
    public int getBookingId() {
        return bookingId;
    }
    
    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }
    
    public Timestamp getCheckInTime() {
        return checkInTime;
    }
    
    public void setCheckInTime(Timestamp checkInTime) {
        this.checkInTime = checkInTime;
    }
    
    public String getSeatAssigned() {
        return seatAssigned;
    }
    
    public void setSeatAssigned(String seatAssigned) {
        this.seatAssigned = seatAssigned;
    }
    
    public String getBoardingPassNumber() {
        return boardingPassNumber;
    }
    
    public void setBoardingPassNumber(String boardingPassNumber) {
        this.boardingPassNumber = boardingPassNumber;
    }
    
    public String getCheckInStatus() {
        return checkInStatus;
    }
    
    public void setCheckInStatus(String checkInStatus) {
        this.checkInStatus = checkInStatus;
    }
    
    @Override
    public String toString() {
        return "CheckIn{" +
                "checkInId=" + checkInId +
                ", bookingId=" + bookingId +
                ", seatAssigned='" + seatAssigned + '\'' +
                ", boardingPassNumber='" + boardingPassNumber + '\'' +
                ", checkInStatus='" + checkInStatus + '\'' +
                '}';
    }
}

