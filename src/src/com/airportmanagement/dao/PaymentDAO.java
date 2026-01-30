package com.airportmanagement.dao;

import com.airportmanagement.model.Payment;
import java.util.List;

public interface PaymentDAO {
    Payment create(Payment payment);
    Payment findById(int paymentId);
    Payment findByTransactionId(String transactionId);
    List<Payment> findByBookingId(int bookingId);
    List<Payment> findAll();
    boolean update(Payment payment);
    boolean updateStatus(int paymentId, String status);
    boolean delete(int paymentId);
}

