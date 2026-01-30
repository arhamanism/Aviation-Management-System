package com.airportmanagement.service;

import com.airportmanagement.dao.BaggageDAO;
import com.airportmanagement.dao.BookingDAO;
import com.airportmanagement.dao.FlightDAO;
import com.airportmanagement.dao.PaymentDAO;
import com.airportmanagement.dao.impl.BaggageDAOImpl;
import com.airportmanagement.dao.impl.BookingDAOImpl;
import com.airportmanagement.dao.impl.FlightDAOImpl;
import com.airportmanagement.dao.impl.PaymentDAOImpl;
import com.airportmanagement.model.Baggage;
import com.airportmanagement.model.Booking;
import com.airportmanagement.model.Flight;
import com.airportmanagement.model.Payment;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportService {
    private FlightDAO flightDAO;
    private BookingDAO bookingDAO;
    private BaggageDAO baggageDAO;
    private PaymentDAO paymentDAO;
    
    public ReportService() {
        this.flightDAO = new FlightDAOImpl();
        this.bookingDAO = new BookingDAOImpl();
        this.baggageDAO = new BaggageDAOImpl();
        this.paymentDAO = new PaymentDAOImpl();
    }
    
    public List<Flight> getDailyFlights(Timestamp date) {
        return flightDAO.findByDate(date);
    }
    
    public int getPassengerCount(int flightId) {
        return bookingDAO.findByFlightId(flightId).size();
    }
    
    public int getTotalPassengerCount() {
        return bookingDAO.findAll().size();
    }
    
    public List<Flight> getCancellations() {
        return flightDAO.findByStatus("CANCELLED");
    }
    
    public int getCancellationCount() {
        return flightDAO.findByStatus("CANCELLED").size();
    }
    
    public List<Baggage> getBaggageStats() {
        return baggageDAO.findAll();
    }
    
    public long getBaggageCountByStatus(String status) {
        return baggageDAO.findAll().stream()
                .filter(b -> b.getStatus().equals(status))
                .count();
    }
    
    public int getTotalBookings() {
        return bookingDAO.findAll().size();
    }
    
    public int getConfirmedBookings() {
        return (int) bookingDAO.findAll().stream()
                .filter(b -> b.getBookingStatus().equals("CONFIRMED"))
                .count();
    }
    
    public Map<String, Object> generateDailyFlightReport(Timestamp date) {
        Map<String, Object> report = new HashMap<>();
        List<Flight> flights = getDailyFlights(date);
        report.put("date", date);
        report.put("totalFlights", flights.size());
        report.put("scheduledFlights", flights.stream().filter(f -> f.getStatus().equals("SCHEDULED")).count());
        report.put("delayedFlights", flights.stream().filter(f -> f.getStatus().equals("DELAYED")).count());
        report.put("completedFlights", flights.stream().filter(f -> f.getStatus().equals("LANDED")).count());
        report.put("flights", flights);
        return report;
    }
    
    public Map<String, Object> generateBaggageReport() {
        Map<String, Object> report = new HashMap<>();
        List<Baggage> allBaggage = getBaggageStats();
        report.put("totalBaggage", allBaggage.size());
        report.put("checkedIn", getBaggageCountByStatus("CHECKED_IN"));
        report.put("loaded", getBaggageCountByStatus("LOADED"));
        report.put("inTransit", getBaggageCountByStatus("IN_TRANSIT"));
        report.put("delivered", getBaggageCountByStatus("DELIVERED"));
        report.put("lost", getBaggageCountByStatus("LOST"));
        report.put("baggageList", allBaggage);
        return report;
    }
    
    public Map<String, Object> generateRevenueReport() {
        Map<String, Object> report = new HashMap<>();
        List<Payment> allPayments = paymentDAO.findAll();
        
        BigDecimal totalRevenue = allPayments.stream()
                .filter(p -> p.getPaymentStatus().equals("COMPLETED"))
                .map(Payment::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        BigDecimal totalRefunds = allPayments.stream()
                .filter(p -> p.getPaymentStatus().equals("REFUNDED"))
                .map(Payment::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        long completedPayments = allPayments.stream()
                .filter(p -> p.getPaymentStatus().equals("COMPLETED"))
                .count();
        
        long refundedPayments = allPayments.stream()
                .filter(p -> p.getPaymentStatus().equals("REFUNDED"))
                .count();
        
        report.put("totalRevenue", totalRevenue);
        report.put("totalRefunds", totalRefunds);
        report.put("netRevenue", totalRevenue.subtract(totalRefunds));
        report.put("completedPayments", completedPayments);
        report.put("refundedPayments", refundedPayments);
        report.put("totalTransactions", allPayments.size());
        report.put("payments", allPayments);
        return report;
    }
    
    public Map<String, Object> generatePassengerStats() {
        Map<String, Object> stats = new HashMap<>();
        List<Booking> allBookings = bookingDAO.findAll();
        
        stats.put("totalPassengers", getTotalPassengerCount());
        stats.put("totalBookings", getTotalBookings());
        stats.put("confirmedBookings", getConfirmedBookings());
        stats.put("cancelledBookings", (int) allBookings.stream()
                .filter(b -> b.getBookingStatus().equals("CANCELLED"))
                .count());
        stats.put("completedBookings", (int) allBookings.stream()
                .filter(b -> b.getBookingStatus().equals("COMPLETED"))
                .count());
        
        Map<Integer, Long> passengersPerFlight = allBookings.stream()
                .filter(b -> b.getBookingStatus().equals("CONFIRMED"))
                .collect(Collectors.groupingBy(Booking::getFlightId, Collectors.counting()));
        
        stats.put("passengersPerFlight", passengersPerFlight);
        stats.put("averagePassengersPerFlight", passengersPerFlight.values().stream()
                .mapToLong(Long::longValue)
                .average()
                .orElse(0.0));
        
        return stats;
    }
    
    public Map<String, Object> generateFinanceRecords() {
        Map<String, Object> records = new HashMap<>();
        List<Payment> allPayments = paymentDAO.findAll();
        
        Map<String, BigDecimal> revenueByMethod = allPayments.stream()
                .filter(p -> p.getPaymentStatus().equals("COMPLETED"))
                .collect(Collectors.groupingBy(
                    Payment::getPaymentMethod,
                    Collectors.reducing(BigDecimal.ZERO, Payment::getAmount, BigDecimal::add)
                ));
        
        Map<String, Long> transactionsByStatus = allPayments.stream()
                .collect(Collectors.groupingBy(Payment::getPaymentStatus, Collectors.counting()));
        
        records.put("allPayments", allPayments);
        records.put("revenueByMethod", revenueByMethod);
        records.put("transactionsByStatus", transactionsByStatus);
        records.put("totalTransactions", allPayments.size());
        
        return records;
    }
    
    public Map<String, Object> generateOperationalReports() {
        Map<String, Object> reports = new HashMap<>();
        reports.put("dailyFlightReport", generateDailyFlightReport(new Timestamp(System.currentTimeMillis())));
        reports.put("baggageReport", generateBaggageReport());
        reports.put("revenueReport", generateRevenueReport());
        reports.put("passengerStats", generatePassengerStats());
        return reports;
    }
}

