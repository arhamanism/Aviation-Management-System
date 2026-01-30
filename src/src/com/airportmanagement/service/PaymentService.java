package com.airportmanagement.service;

import com.airportmanagement.dao.BookingDAO;
import com.airportmanagement.dao.PaymentDAO;
import com.airportmanagement.dao.impl.BookingDAOImpl;
import com.airportmanagement.dao.impl.PaymentDAOImpl;
import com.airportmanagement.model.Payment;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class PaymentService {
    private PaymentDAO paymentDAO;
    private BookingDAO bookingDAO;
    
    public PaymentService() {
        this.paymentDAO = new PaymentDAOImpl();
        this.bookingDAO = new BookingDAOImpl();
    }
    
    public Payment processPayment(int bookingId, BigDecimal amount, String paymentMethod) {
        if (bookingDAO.findById(bookingId) == null) {
            System.err.println("Booking not found");
            return null;
        }
        
        String transactionId = generateTransactionId();
        Payment payment = new Payment(bookingId, amount, paymentMethod, "COMPLETED", transactionId);
        return paymentDAO.create(payment);
    }
    
    public boolean processRefund(int paymentId) {
        Payment payment = paymentDAO.findById(paymentId);
        if (payment == null) {
            System.err.println("Payment not found");
            return false;
        }
        return paymentDAO.updateStatus(paymentId, "REFUNDED");
    }
    
    public List<Payment> getPaymentHistory(int bookingId) {
        return paymentDAO.findByBookingId(bookingId);
    }
    
    public Payment getPaymentById(int paymentId) {
        return paymentDAO.findById(paymentId);
    }
    
    private String generateTransactionId() {
        return "TXN" + UUID.randomUUID().toString().substring(0, 12).toUpperCase();
    }
}

