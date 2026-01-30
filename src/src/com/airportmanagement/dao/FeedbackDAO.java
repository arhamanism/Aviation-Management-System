package com.airportmanagement.dao;

import com.airportmanagement.model.Feedback;
import java.util.List;

public interface FeedbackDAO {
    Feedback create(Feedback feedback);
    Feedback findById(int feedbackId);
    List<Feedback> findAll();
    List<Feedback> findByPassengerId(int passengerId);
    List<Feedback> findByType(String feedbackType);
    boolean update(Feedback feedback);
    boolean updateStatus(int feedbackId, String status);
    boolean delete(int feedbackId);
}

