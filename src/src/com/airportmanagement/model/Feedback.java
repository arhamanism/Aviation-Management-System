package com.airportmanagement.model;

import java.sql.Timestamp;

public class Feedback {
    private int feedbackId;
    private Integer passengerId;
    private Integer bookingId;
    private Integer rating;
    private String feedbackType;
    private String comments;
    private String status;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    public Feedback() {}
    
    public Feedback(Integer passengerId, Integer bookingId, Integer rating,
                   String feedbackType, String comments, String status) {
        this.passengerId = passengerId;
        this.bookingId = bookingId;
        this.rating = rating;
        this.feedbackType = feedbackType;
        this.comments = comments;
        this.status = status;
    }
    
    public int getFeedbackId() {
        return feedbackId;
    }
    
    public void setFeedbackId(int feedbackId) {
        this.feedbackId = feedbackId;
    }
    
    public Integer getPassengerId() {
        return passengerId;
    }
    
    public void setPassengerId(Integer passengerId) {
        this.passengerId = passengerId;
    }
    
    public Integer getBookingId() {
        return bookingId;
    }
    
    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }
    
    public Integer getRating() {
        return rating;
    }
    
    public void setRating(Integer rating) {
        this.rating = rating;
    }
    
    public String getFeedbackType() {
        return feedbackType;
    }
    
    public void setFeedbackType(String feedbackType) {
        this.feedbackType = feedbackType;
    }
    
    public String getComments() {
        return comments;
    }
    
    public void setComments(String comments) {
        this.comments = comments;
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
        return "Feedback{" +
                "feedbackId=" + feedbackId +
                ", passengerId=" + passengerId +
                ", bookingId=" + bookingId +
                ", rating=" + rating +
                ", feedbackType='" + feedbackType + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}

