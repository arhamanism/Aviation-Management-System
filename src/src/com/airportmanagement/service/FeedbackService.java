package com.airportmanagement.service;

import com.airportmanagement.dao.FeedbackDAO;
import com.airportmanagement.dao.impl.FeedbackDAOImpl;
import com.airportmanagement.model.Feedback;

import java.util.List;

public class FeedbackService {
    private FeedbackDAO feedbackDAO;
    
    public FeedbackService() {
        this.feedbackDAO = new FeedbackDAOImpl();
    }
    
    public Feedback submitFeedback(Integer passengerId, Integer bookingId, Integer rating,
                                   String feedbackType, String comments) {
        Feedback feedback = new Feedback(passengerId, bookingId, rating, feedbackType, comments, "PENDING");
        return feedbackDAO.create(feedback);
    }
    
    public List<Feedback> getFeedbackByType(String feedbackType) {
        return feedbackDAO.findByType(feedbackType);
    }
    
    public boolean resolveFeedback(int feedbackId) {
        return feedbackDAO.updateStatus(feedbackId, "RESOLVED");
    }
    
    public Feedback getFeedbackById(int feedbackId) {
        return feedbackDAO.findById(feedbackId);
    }
    
    public List<Feedback> getAllFeedback() {
        return feedbackDAO.findAll();
    }
}

