package com.airportmanagement.ui;

import com.airportmanagement.model.*;
import com.airportmanagement.service.*;
import com.airportmanagement.util.InputHelper;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class AirportManagementApp {
    private FlightService flightService;
    private BookingService bookingService;
    private PassengerService passengerService;
    private CheckInService checkInService;
    private BaggageService baggageService;
    private StaffService staffService;
    private MaintenanceService maintenanceService;
    private RunwayScheduleService runwayScheduleService;
    private FlightStatusService flightStatusService;
    private PaymentService paymentService;
    private SecurityLogService securityLogService;
    private FeedbackService feedbackService;
    private ReportService reportService;
    private AircraftService aircraftService;
    private TerminalService terminalService;
    private GateService gateService;
    
    public AirportManagementApp() {
        this.flightService = new FlightService();
        this.bookingService = new BookingService();
        this.passengerService = new PassengerService();
        this.checkInService = new CheckInService();
        this.baggageService = new BaggageService();
        this.staffService = new StaffService();
        this.maintenanceService = new MaintenanceService();
        this.runwayScheduleService = new RunwayScheduleService();
        this.flightStatusService = new FlightStatusService();
        this.paymentService = new PaymentService();
        this.securityLogService = new SecurityLogService();
        this.feedbackService = new FeedbackService();
        this.reportService = new ReportService();
        this.aircraftService = new AircraftService();
        this.terminalService = new TerminalService();
        this.gateService = new GateService();
    }
    
    public void run() {
        while (true) {
            showMainMenu();
            int choice = InputHelper.readInt("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    manageFlights();
                    break;
                case 2:
                    manageBookings();
                    break;
                case 3:
                    managePassengers();
                    break;
                case 4:
                    manageCheckIn();
                    break;
                case 5:
                    manageBaggage();
                    break;
                case 6:
                    manageStaff();
                    break;
                case 7:
                    manageAircraft();
                    break;
                case 8:
                    manageTerminalsGates();
                    break;
                case 9:
                    manageRunwaySchedule();
                    break;
                case 10:
                    manageFlightStatus();
                    break;
                case 11:
                    managePayments();
                    break;
                case 12:
                    manageSecurityLogs();
                    break;
                case 13:
                    manageMaintenance();
                    break;
                case 14:
                    manageFeedback();
                    break;
                case 15:
                    viewReports();
                    break;
                case 0:
                    System.out.println("Thank you for using Airport Management System!");
                    InputHelper.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private void showMainMenu() {
        System.out.println("\n========== AIRPORT MANAGEMENT SYSTEM ==========");
        System.out.println("1.  Manage Flights");
        System.out.println("2.  Manage Bookings");
        System.out.println("3.  Manage Passengers");
        System.out.println("4.  Check-in Management");
        System.out.println("5.  Baggage Handling");
        System.out.println("6.  Staff Management");
        System.out.println("7.  Aircraft Management");
        System.out.println("8.  Terminal & Gate Management");
        System.out.println("9.  Runway Scheduling");
        System.out.println("10. Flight Status Updates");
        System.out.println("11. Payment & Billing");
        System.out.println("12. Security Clearance Logs");
        System.out.println("13. Maintenance Scheduling");
        System.out.println("14. Customer Feedback/Complaints");
        System.out.println("15. Reports & Analytics");
        System.out.println("0.  Exit");
        System.out.println("================================================");
    }
    
    private void manageFlights() {
        System.out.println("\n--- Flight Management ---");
        System.out.println("1. Create Flight");
        System.out.println("2. Update Flight");
        System.out.println("3. Cancel Flight");
        System.out.println("4. View All Flights");
        System.out.println("5. View Flight by ID");
        System.out.println("6. Back to Main Menu");
        
        int choice = InputHelper.readInt("Enter choice: ");
        switch (choice) {
            case 1:
                createFlight();
                break;
            case 2:
                updateFlight();
                break;
            case 3:
                cancelFlight();
                break;
            case 4:
                viewAllFlights();
                break;
            case 5:
                viewFlightById();
                break;
        }
    }
    
    private void createFlight() {
        String flightNumber = InputHelper.readString("Enter flight number: ");
        int aircraftId = InputHelper.readInt("Enter aircraft ID: ");
        String origin = InputHelper.readString("Enter origin: ");
        String destination = InputHelper.readString("Enter destination: ");
        LocalDateTime depTime = InputHelper.readDateTime("Enter scheduled departure (yyyy-MM-dd HH:mm): ");
        LocalDateTime arrTime = InputHelper.readDateTime("Enter scheduled arrival (yyyy-MM-dd HH:mm): ");
        String gateIdStr = InputHelper.readString("Enter gate ID (or press Enter to skip): ");
        Integer gateId = gateIdStr.isEmpty() ? null : Integer.parseInt(gateIdStr);
        
        Flight flight = new Flight(flightNumber, aircraftId, origin, destination,
                Timestamp.valueOf(depTime), Timestamp.valueOf(arrTime), gateId, "SCHEDULED");
        Flight created = flightService.createFlight(flight);
        if (created != null) {
            System.out.println("Flight created successfully: " + created);
        }
    }
    
    private void updateFlight() {
        int flightId = InputHelper.readInt("Enter flight ID to update: ");
        Flight flight = flightService.getFlightById(flightId);
        if (flight == null) {
            System.out.println("Flight not found");
            return;
        }
        
        String flightNumber = InputHelper.readString("Enter new flight number (current: " + flight.getFlightNumber() + "): ");
        if (!flightNumber.isEmpty()) flight.setFlightNumber(flightNumber);
        
        String origin = InputHelper.readString("Enter new origin (current: " + flight.getOrigin() + "): ");
        if (!origin.isEmpty()) flight.setOrigin(origin);
        
        String destination = InputHelper.readString("Enter new destination (current: " + flight.getDestination() + "): ");
        if (!destination.isEmpty()) flight.setDestination(destination);
        
        Flight updated = flightService.updateFlight(flight);
        if (updated != null) {
            System.out.println("Flight updated successfully");
        }
    }
    
    private void cancelFlight() {
        int flightId = InputHelper.readInt("Enter flight ID to cancel: ");
        if (flightService.cancelFlight(flightId)) {
            System.out.println("Flight cancelled successfully");
        }
    }
    
    private void viewAllFlights() {
        List<Flight> flights = flightService.getAllFlights();
        flights.forEach(System.out::println);
    }
    
    private void viewFlightById() {
        int flightId = InputHelper.readInt("Enter flight ID: ");
        Flight flight = flightService.getFlightById(flightId);
        if (flight != null) {
            System.out.println(flight);
        } else {
            System.out.println("Flight not found");
        }
    }
    
    private void manageBookings() {
        System.out.println("\n--- Booking Management ---");
        System.out.println("1. Create Booking");
        System.out.println("2. Cancel Booking");
        System.out.println("3. View All Bookings");
        System.out.println("4. View Bookings by Passenger");
        System.out.println("5. View Bookings by Flight");
        System.out.println("6. Back to Main Menu");
        
        int choice = InputHelper.readInt("Enter choice: ");
        switch (choice) {
            case 1:
                createBooking();
                break;
            case 2:
                cancelBooking();
                break;
            case 3:
                viewAllBookings();
                break;
            case 4:
                viewBookingsByPassenger();
                break;
            case 5:
                viewBookingsByFlight();
                break;
        }
    }
    
    private void createBooking() {
        int passengerId = InputHelper.readInt("Enter passenger ID: ");
        int flightId = InputHelper.readInt("Enter flight ID: ");
        String seatNumber = InputHelper.readString("Enter seat number: ");
        double price = InputHelper.readDouble("Enter ticket price: ");
        
        Booking booking = bookingService.createBooking(passengerId, flightId, seatNumber, BigDecimal.valueOf(price));
        if (booking != null) {
            System.out.println("Booking created successfully: " + booking);
        }
    }
    
    private void cancelBooking() {
        int bookingId = InputHelper.readInt("Enter booking ID to cancel: ");
        if (bookingService.cancelBooking(bookingId)) {
            System.out.println("Booking cancelled successfully");
        }
    }
    
    private void viewAllBookings() {
        List<Booking> bookings = bookingService.getAllBookings();
        bookings.forEach(System.out::println);
    }
    
    private void viewBookingsByPassenger() {
        int passengerId = InputHelper.readInt("Enter passenger ID: ");
        List<Booking> bookings = bookingService.getBookingsByPassenger(passengerId);
        bookings.forEach(System.out::println);
    }
    
    private void viewBookingsByFlight() {
        int flightId = InputHelper.readInt("Enter flight ID: ");
        List<Booking> bookings = bookingService.getBookingsByFlight(flightId);
        bookings.forEach(System.out::println);
    }
    
    private void managePassengers() {
        System.out.println("\n--- Passenger Management ---");
        System.out.println("1. Create Passenger");
        System.out.println("2. Update Passenger");
        System.out.println("3. Delete Passenger");
        System.out.println("4. View All Passengers");
        System.out.println("5. View Passenger by ID");
        System.out.println("6. Back to Main Menu");
        
        int choice = InputHelper.readInt("Enter choice: ");
        switch (choice) {
            case 1:
                createPassenger();
                break;
            case 2:
                updatePassenger();
                break;
            case 3:
                deletePassenger();
                break;
            case 4:
                viewAllPassengers();
                break;
            case 5:
                viewPassengerById();
                break;
        }
    }
    
    private void createPassenger() {
        String firstName = InputHelper.readString("Enter first name: ");
        String lastName = InputHelper.readString("Enter last name: ");
        String email = InputHelper.readString("Enter email: ");
        String phone = InputHelper.readString("Enter phone: ");
        String passport = InputHelper.readString("Enter passport number: ");
        LocalDate dob = InputHelper.readDate("Enter date of birth (yyyy-MM-dd): ");
        
        Passenger passenger = passengerService.createPassenger(firstName, lastName, email, phone, passport, Date.valueOf(dob));
        if (passenger != null) {
            System.out.println("Passenger created successfully: " + passenger);
        }
    }
    
    private void updatePassenger() {
        int passengerId = InputHelper.readInt("Enter passenger ID: ");
        Passenger passenger = passengerService.getPassengerById(passengerId);
        if (passenger == null) {
            System.out.println("Passenger not found");
            return;
        }
        
        String email = InputHelper.readString("Enter new email (current: " + passenger.getEmail() + "): ");
        if (!email.isEmpty()) passenger.setEmail(email);
        
        String phone = InputHelper.readString("Enter new phone (current: " + passenger.getPhone() + "): ");
        if (!phone.isEmpty()) passenger.setPhone(phone);
        
        Passenger updated = passengerService.updatePassenger(passenger);
        if (updated != null) {
            System.out.println("Passenger updated successfully");
        }
    }
    
    private void deletePassenger() {
        int passengerId = InputHelper.readInt("Enter passenger ID to delete: ");
        if (passengerService.deletePassenger(passengerId)) {
            System.out.println("Passenger deleted successfully");
        }
    }
    
    private void viewAllPassengers() {
        List<Passenger> passengers = passengerService.getAllPassengers();
        passengers.forEach(System.out::println);
    }
    
    private void viewPassengerById() {
        int passengerId = InputHelper.readInt("Enter passenger ID: ");
        Passenger passenger = passengerService.getPassengerById(passengerId);
        if (passenger != null) {
            System.out.println(passenger);
        } else {
            System.out.println("Passenger not found");
        }
    }
    
    private void manageCheckIn() {
        System.out.println("\n--- Check-in Management ---");
        System.out.println("1. Check-in Passenger");
        System.out.println("2. Assign Seat");
        System.out.println("3. View Check-in by Booking");
        System.out.println("4. Back to Main Menu");
        
        int choice = InputHelper.readInt("Enter choice: ");
        switch (choice) {
            case 1:
                checkInPassenger();
                break;
            case 2:
                assignSeat();
                break;
            case 3:
                viewCheckIn();
                break;
        }
    }
    
    private void checkInPassenger() {
        int bookingId = InputHelper.readInt("Enter booking ID: ");
        String seat = InputHelper.readString("Enter seat number: ");
        
        CheckIn checkIn = checkInService.checkInPassenger(bookingId, seat);
        if (checkIn != null) {
            System.out.println("Check-in successful. Boarding pass: " + checkIn.getBoardingPassNumber());
        }
    }
    
    private void assignSeat() {
        int checkInId = InputHelper.readInt("Enter check-in ID: ");
        String seat = InputHelper.readString("Enter new seat number: ");
        
        CheckIn checkIn = checkInService.assignSeat(checkInId, seat);
        if (checkIn != null) {
            System.out.println("Seat assigned successfully");
        }
    }
    
    private void viewCheckIn() {
        int bookingId = InputHelper.readInt("Enter booking ID: ");
        CheckIn checkIn = checkInService.getCheckInByBooking(bookingId);
        if (checkIn != null) {
            System.out.println(checkIn);
        } else {
            System.out.println("Check-in not found");
        }
    }
    
    private void manageBaggage() {
        System.out.println("\n--- Baggage Management ---");
        System.out.println("1. Register Baggage");
        System.out.println("2. Update Baggage Status");
        System.out.println("3. Track Baggage");
        System.out.println("4. View Baggage by Booking");
        System.out.println("5. Back to Main Menu");
        
        int choice = InputHelper.readInt("Enter choice: ");
        switch (choice) {
            case 1:
                registerBaggage();
                break;
            case 2:
                updateBaggageStatus();
                break;
            case 3:
                trackBaggage();
                break;
            case 4:
                viewBaggageByBooking();
                break;
        }
    }
    
    private void registerBaggage() {
        int bookingId = InputHelper.readInt("Enter booking ID: ");
        double weight = InputHelper.readDouble("Enter weight (kg): ");
        
        Baggage baggage = baggageService.registerBaggage(bookingId, BigDecimal.valueOf(weight));
        if (baggage != null) {
            System.out.println("Baggage registered. Tag: " + baggage.getBaggageTag());
        }
    }
    
    private void updateBaggageStatus() {
        int baggageId = InputHelper.readInt("Enter baggage ID: ");
        System.out.println("Status options: CHECKED_IN, LOADED, IN_TRANSIT, DELIVERED, LOST");
        String status = InputHelper.readString("Enter new status: ");
        
        if (baggageService.updateBaggageStatus(baggageId, status)) {
            System.out.println("Baggage status updated");
        }
    }
    
    private void trackBaggage() {
        String tag = InputHelper.readString("Enter baggage tag: ");
        Baggage baggage = baggageService.trackBaggage(tag);
        if (baggage != null) {
            System.out.println(baggage);
        } else {
            System.out.println("Baggage not found");
        }
    }
    
    private void viewBaggageByBooking() {
        int bookingId = InputHelper.readInt("Enter booking ID: ");
        List<Baggage> baggageList = baggageService.getBaggageByBooking(bookingId);
        baggageList.forEach(System.out::println);
    }
    
    private void manageStaff() {
        System.out.println("\n--- Staff Management ---");
        System.out.println("1. Add Staff");
        System.out.println("2. Update Staff");
        System.out.println("3. Delete Staff");
        System.out.println("4. View All Staff");
        System.out.println("5. View Staff by Role");
        System.out.println("6. Back to Main Menu");
        
        int choice = InputHelper.readInt("Enter choice: ");
        switch (choice) {
            case 1:
                addStaff();
                break;
            case 2:
                updateStaff();
                break;
            case 3:
                deleteStaff();
                break;
            case 4:
                viewAllStaff();
                break;
            case 5:
                viewStaffByRole();
                break;
        }
    }
    
    private void addStaff() {
        String firstName = InputHelper.readString("Enter first name: ");
        String lastName = InputHelper.readString("Enter last name: ");
        String email = InputHelper.readString("Enter email: ");
        String phone = InputHelper.readString("Enter phone: ");
        System.out.println("Roles: PILOT, CABIN_CREW, GROUND_STAFF, ADMIN");
        String role = InputHelper.readString("Enter role: ");
        String employeeId = InputHelper.readString("Enter employee ID: ");
        LocalDate hireDate = InputHelper.readDate("Enter hire date (yyyy-MM-dd): ");
        
        Staff staff = staffService.createStaff(firstName, lastName, email, phone, role, employeeId, Date.valueOf(hireDate), "ACTIVE");
        if (staff != null) {
            System.out.println("Staff added successfully: " + staff);
        }
    }
    
    private void updateStaff() {
        int staffId = InputHelper.readInt("Enter staff ID: ");
        Staff staff = staffService.getStaffById(staffId);
        if (staff == null) {
            System.out.println("Staff not found");
            return;
        }
        
        String status = InputHelper.readString("Enter new status (ACTIVE, ON_LEAVE, TERMINATED): ");
        if (!status.isEmpty()) staff.setStatus(status);
        
        Staff updated = staffService.updateStaff(staff);
        if (updated != null) {
            System.out.println("Staff updated successfully");
        }
    }
    
    private void deleteStaff() {
        int staffId = InputHelper.readInt("Enter staff ID to delete: ");
        if (staffService.deleteStaff(staffId)) {
            System.out.println("Staff deleted successfully");
        }
    }
    
    private void viewAllStaff() {
        List<Staff> staffList = staffService.getAllStaff();
        staffList.forEach(System.out::println);
    }
    
    private void viewStaffByRole() {
        System.out.println("Roles: PILOT, CABIN_CREW, GROUND_STAFF, ADMIN");
        String role = InputHelper.readString("Enter role: ");
        List<Staff> staffList = staffService.getStaffByRole(role);
        staffList.forEach(System.out::println);
    }
    
    private void manageAircraft() {
        System.out.println("\n--- Aircraft Management ---");
        System.out.println("1. Add Aircraft");
        System.out.println("2. Update Aircraft");
        System.out.println("3. View All Aircraft");
        System.out.println("4. Back to Main Menu");
        
        int choice = InputHelper.readInt("Enter choice: ");
        switch (choice) {
            case 1:
                String regNum = InputHelper.readString("Enter registration number: ");
                String model = InputHelper.readString("Enter model: ");
                int capacity = InputHelper.readInt("Enter capacity: ");
                Aircraft aircraft = aircraftService.createAircraft(regNum, model, capacity, "ACTIVE");
                if (aircraft != null) {
                    System.out.println("Aircraft added: " + aircraft);
                }
                break;
            case 2:
                int aircraftId = InputHelper.readInt("Enter aircraft ID: ");
                Aircraft ac = aircraftService.getAircraftById(aircraftId);
                if (ac != null) {
                    String status = InputHelper.readString("Enter new status (ACTIVE, MAINTENANCE, RETIRED): ");
                    ac.setStatus(status);
                    aircraftService.updateAircraft(ac);
                    System.out.println("Aircraft updated");
                }
                break;
            case 3:
                aircraftService.getAllAircraft().forEach(System.out::println);
                break;
        }
    }
    
    private void manageTerminalsGates() {
        System.out.println("\n--- Terminal & Gate Management ---");
        System.out.println("1. Add Terminal");
        System.out.println("2. Add Gate");
        System.out.println("3. View All Terminals");
        System.out.println("4. View Gates by Terminal");
        System.out.println("5. Back to Main Menu");
        
        int choice = InputHelper.readInt("Enter choice: ");
        switch (choice) {
            case 1:
                String name = InputHelper.readString("Enter terminal name: ");
                int capacity = InputHelper.readInt("Enter capacity: ");
                Terminal terminal = terminalService.createTerminal(name, capacity, "OPERATIONAL");
                if (terminal != null) {
                    System.out.println("Terminal created: " + terminal);
                }
                break;
            case 2:
                String gateNum = InputHelper.readString("Enter gate number: ");
                int terminalId = InputHelper.readInt("Enter terminal ID: ");
                Gate gate = gateService.createGate(gateNum, terminalId, "AVAILABLE");
                if (gate != null) {
                    System.out.println("Gate created: " + gate);
                }
                break;
            case 3:
                terminalService.getAllTerminals().forEach(System.out::println);
                break;
            case 4:
                int termId = InputHelper.readInt("Enter terminal ID: ");
                gateService.getGatesByTerminal(termId).forEach(System.out::println);
                break;
        }
    }
    
    private void manageRunwaySchedule() {
        System.out.println("\n--- Runway Scheduling ---");
        int flightId = InputHelper.readInt("Enter flight ID: ");
        String runway = InputHelper.readString("Enter runway number: ");
        LocalDateTime time = InputHelper.readDateTime("Enter scheduled time (yyyy-MM-dd HH:mm): ");
        
        RunwaySchedule schedule = runwayScheduleService.scheduleRunway(flightId, runway, Timestamp.valueOf(time));
        if (schedule != null) {
            System.out.println("Runway scheduled: " + schedule);
        }
    }
    
    private void manageFlightStatus() {
        System.out.println("\n--- Flight Status Update ---");
        int flightId = InputHelper.readInt("Enter flight ID: ");
        System.out.println("Status: ON_TIME, DELAYED, BOARDING, IN_FLIGHT, LANDED, CANCELLED");
        String status = InputHelper.readString("Enter status: ");
        String delayReason = InputHelper.readString("Enter delay reason (if any): ");
        
        FlightStatus flightStatus = flightStatusService.updateFlightStatus(flightId, status, null, null, delayReason);
        if (flightStatus != null) {
            System.out.println("Flight status updated");
        }
    }
    
    private void managePayments() {
        System.out.println("\n--- Payment Management ---");
        System.out.println("1. Process Payment");
        System.out.println("2. Process Refund");
        System.out.println("3. View Payment History");
        
        int choice = InputHelper.readInt("Enter choice: ");
        switch (choice) {
            case 1:
                int bookingId = InputHelper.readInt("Enter booking ID: ");
                double amount = InputHelper.readDouble("Enter amount: ");
                System.out.println("Methods: CREDIT_CARD, DEBIT_CARD, CASH, ONLINE");
                String method = InputHelper.readString("Enter payment method: ");
                Payment payment = paymentService.processPayment(bookingId, BigDecimal.valueOf(amount), method);
                if (payment != null) {
                    System.out.println("Payment processed: " + payment.getTransactionId());
                }
                break;
            case 2:
                int paymentId = InputHelper.readInt("Enter payment ID: ");
                if (paymentService.processRefund(paymentId)) {
                    System.out.println("Refund processed");
                }
                break;
            case 3:
                int bookId = InputHelper.readInt("Enter booking ID: ");
                paymentService.getPaymentHistory(bookId).forEach(System.out::println);
                break;
        }
    }
    
    private void manageSecurityLogs() {
        System.out.println("\n--- Security Logs ---");
        System.out.println("1. Log Security Check");
        System.out.println("2. View All Logs");
        
        int choice = InputHelper.readInt("Enter choice: ");
        switch (choice) {
            case 1:
                String type = InputHelper.readString("Clearance type (PASSENGER/STAFF/VISITOR): ");
                String status = InputHelper.readString("Status (APPROVED/DENIED/PENDING): ");
                String notes = InputHelper.readString("Notes: ");
                SecurityLog log = securityLogService.logSecurityCheck(null, null, type, status, notes);
                if (log != null) {
                    System.out.println("Security log created");
                }
                break;
            case 2:
                securityLogService.getSecurityLogs().forEach(System.out::println);
                break;
        }
    }
    
    private void manageMaintenance() {
        System.out.println("\n--- Maintenance Management ---");
        System.out.println("1. Schedule Maintenance");
        System.out.println("2. Complete Maintenance");
        System.out.println("3. View Maintenance Schedule");
        
        int choice = InputHelper.readInt("Enter choice: ");
        switch (choice) {
            case 1:
                int aircraftId = InputHelper.readInt("Enter aircraft ID: ");
                System.out.println("Types: ROUTINE, REPAIR, INSPECTION, OVERHAUL");
                String type = InputHelper.readString("Enter maintenance type: ");
                LocalDateTime scheduled = InputHelper.readDateTime("Enter scheduled date (yyyy-MM-dd HH:mm): ");
                String desc = InputHelper.readString("Enter description: ");
                double cost = InputHelper.readDouble("Enter cost: ");
                Maintenance maintenance = maintenanceService.scheduleMaintenance(aircraftId, type, Timestamp.valueOf(scheduled), desc, BigDecimal.valueOf(cost));
                if (maintenance != null) {
                    System.out.println("Maintenance scheduled");
                }
                break;
            case 2:
                int maintId = InputHelper.readInt("Enter maintenance ID: ");
                LocalDateTime completed = InputHelper.readDateTime("Enter completion date (yyyy-MM-dd HH:mm): ");
                if (maintenanceService.completeMaintenance(maintId, Timestamp.valueOf(completed))) {
                    System.out.println("Maintenance completed");
                }
                break;
            case 3:
                int acId = InputHelper.readInt("Enter aircraft ID: ");
                maintenanceService.getMaintenanceSchedule(acId).forEach(System.out::println);
                break;
        }
    }
    
    private void manageFeedback() {
        System.out.println("\n--- Feedback Management ---");
        System.out.println("1. Submit Feedback");
        System.out.println("2. View All Feedback");
        System.out.println("3. Resolve Feedback");
        
        int choice = InputHelper.readInt("Enter choice: ");
        switch (choice) {
            case 1:
                System.out.println("Types: COMPLIMENT, COMPLAINT, SUGGESTION");
                String type = InputHelper.readString("Enter feedback type: ");
                int rating = InputHelper.readInt("Enter rating (1-5): ");
                String comments = InputHelper.readString("Enter comments: ");
                Feedback feedback = feedbackService.submitFeedback(null, null, rating, type, comments);
                if (feedback != null) {
                    System.out.println("Feedback submitted");
                }
                break;
            case 2:
                feedbackService.getAllFeedback().forEach(System.out::println);
                break;
            case 3:
                int feedbackId = InputHelper.readInt("Enter feedback ID: ");
                if (feedbackService.resolveFeedback(feedbackId)) {
                    System.out.println("Feedback resolved");
                }
                break;
        }
    }
    
    private void viewReports() {
        System.out.println("\n--- Reports & Analytics ---");
        System.out.println("1. Daily Flights");
        System.out.println("2. Passenger Count");
        System.out.println("3. Cancellations");
        System.out.println("4. Baggage Statistics");
        
        int choice = InputHelper.readInt("Enter choice: ");
        switch (choice) {
            case 1:
                LocalDateTime date = InputHelper.readDateTime("Enter date (yyyy-MM-dd HH:mm): ");
                List<Flight> flights = reportService.getDailyFlights(Timestamp.valueOf(date));
                System.out.println("Flights on " + date.toLocalDate() + ": " + flights.size());
                flights.forEach(System.out::println);
                break;
            case 2:
                System.out.println("Total passengers: " + reportService.getTotalPassengerCount());
                break;
            case 3:
                System.out.println("Total cancellations: " + reportService.getCancellationCount());
                reportService.getCancellations().forEach(System.out::println);
                break;
            case 4:
                System.out.println("Total baggage: " + reportService.getBaggageStats().size());
                System.out.println("Loaded: " + reportService.getBaggageCountByStatus("LOADED"));
                System.out.println("Delivered: " + reportService.getBaggageCountByStatus("DELIVERED"));
                break;
        }
    }
    
    public static void main(String[] args) {
        AirportManagementApp app = new AirportManagementApp();
        app.run();
    }
}

