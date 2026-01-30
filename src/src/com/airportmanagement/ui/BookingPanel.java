package com.airportmanagement.ui;

import com.airportmanagement.model.Booking;
import com.airportmanagement.model.Flight;
import com.airportmanagement.model.Passenger;
import com.airportmanagement.service.BookingService;
import com.airportmanagement.service.FlightService;
import com.airportmanagement.service.PassengerService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

public class BookingPanel extends JPanel {
    private BookingService bookingService;
    private PassengerService passengerService;
    private FlightService flightService;
    private JTable bookingTable;
    private DefaultTableModel tableModel;
    private JComboBox<String> passengerCombo, flightCombo;
    private JTextField seatField, priceField;
    private JComboBox<String> statusCombo;
    private JButton addButton, updateButton, deleteButton, cancelButton, refreshButton;
    private int selectedBookingId = -1;
    
    public BookingPanel() {
        this.bookingService = new BookingService();
        this.passengerService = new PassengerService();
        this.flightService = new FlightService();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initializeComponents();
        setupLayout();
        refreshData();
    }
    
    private void initializeComponents() {
        String[] columns = {"ID", "Passenger", "Flight", "Seat", "Price", "Status", "Booking Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        bookingTable = new JTable(tableModel);
        bookingTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        bookingTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = bookingTable.getSelectedRow();
                if (row >= 0) {
                    selectedBookingId = (Integer) tableModel.getValueAt(row, 0);
                    loadBookingData(selectedBookingId);
                }
            }
        });
        
        passengerCombo = new JComboBox<>();
        flightCombo = new JComboBox<>();
        seatField = new JTextField(15);
        priceField = new JTextField(15);
        statusCombo = new JComboBox<>(new String[]{"CONFIRMED", "CANCELLED", "COMPLETED"});
        
        addButton = new JButton("Add Booking");
        updateButton = new JButton("Update Booking");
        cancelButton = new JButton("Cancel Booking");
        deleteButton = new JButton("Delete Booking");
        refreshButton = new JButton("Refresh");
        
        addButton.addActionListener(e -> addBooking());
        updateButton.addActionListener(e -> updateBooking());
        cancelButton.addActionListener(e -> cancelBooking());
        deleteButton.addActionListener(e -> deleteBooking());
        refreshButton.addActionListener(e -> refreshData());
        
        loadCombos();
    }
    
    private void loadCombos() {
        passengerCombo.removeAllItems();
        passengerCombo.addItem("-- Select Passenger --");
        List<Passenger> passengers = passengerService.getAllPassengers();
        for (Passenger p : passengers) {
            passengerCombo.addItem(p.getPassengerId() + " - " + p.getFirstName() + " " + p.getLastName());
        }
        
        flightCombo.removeAllItems();
        flightCombo.addItem("-- Select Flight --");
        List<Flight> flights = flightService.getAllFlights();
        for (Flight f : flights) {
            flightCombo.addItem(f.getFlightId() + " - " + f.getFlightNumber() + " (" + f.getOrigin() + " to " + f.getDestination() + ")");
        }
    }
    
    private void setupLayout() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Passenger:"), gbc);
        gbc.gridx = 1;
        formPanel.add(passengerCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Flight:"), gbc);
        gbc.gridx = 1;
        formPanel.add(flightCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Seat Number:"), gbc);
        gbc.gridx = 1;
        formPanel.add(seatField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Ticket Price:"), gbc);
        gbc.gridx = 1;
        formPanel.add(priceField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1;
        formPanel.add(statusCombo, gbc);
        
        formPanel.setBorder(BorderFactory.createTitledBorder("Booking Information"));
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(cancelButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        
        JScrollPane scrollPane = new JScrollPane(bookingTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Bookings"));
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private void refreshData() {
        tableModel.setRowCount(0);
        List<Booking> bookings = bookingService.getAllBookings();
        for (Booking b : bookings) {
            Passenger p = passengerService.getPassengerById(b.getPassengerId());
            Flight f = flightService.getFlightById(b.getFlightId());
            String passengerName = p != null ? p.getFirstName() + " " + p.getLastName() : "N/A";
            String flightInfo = f != null ? f.getFlightNumber() : "N/A";
            
            tableModel.addRow(new Object[]{
                b.getBookingId(),
                passengerName,
                flightInfo,
                b.getSeatNumber(),
                b.getTicketPrice(),
                b.getBookingStatus(),
                b.getBookingDate() != null ? b.getBookingDate().toString() : ""
            });
        }
        loadCombos();
    }
    
    private void loadBookingData(int bookingId) {
        Booking booking = bookingService.getBookingById(bookingId);
        if (booking != null) {
            // Set passenger combo
            for (int i = 0; i < passengerCombo.getItemCount(); i++) {
                if (passengerCombo.getItemAt(i).toString().startsWith(booking.getPassengerId() + " -")) {
                    passengerCombo.setSelectedIndex(i);
                    break;
                }
            }
            
            // Set flight combo
            for (int i = 0; i < flightCombo.getItemCount(); i++) {
                if (flightCombo.getItemAt(i).toString().startsWith(booking.getFlightId() + " -")) {
                    flightCombo.setSelectedIndex(i);
                    break;
                }
            }
            
            seatField.setText(booking.getSeatNumber());
            priceField.setText(booking.getTicketPrice().toString());
            statusCombo.setSelectedItem(booking.getBookingStatus());
        }
    }
    
    private void addBooking() {
        try {
            String passengerStr = (String) passengerCombo.getSelectedItem();
            if (passengerStr == null || passengerStr.equals("-- Select Passenger --")) {
                JOptionPane.showMessageDialog(this, "Please select a passenger", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int passengerId = Integer.parseInt(passengerStr.split(" -")[0]);
            
            String flightStr = (String) flightCombo.getSelectedItem();
            if (flightStr == null || flightStr.equals("-- Select Flight --")) {
                JOptionPane.showMessageDialog(this, "Please select a flight", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int flightId = Integer.parseInt(flightStr.split(" -")[0]);
            
            String seat = seatField.getText().trim();
            BigDecimal price = new BigDecimal(priceField.getText().trim());
            
            Booking booking = bookingService.createBooking(passengerId, flightId, seat, price);
            if (booking != null) {
                JOptionPane.showMessageDialog(this, "Booking created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                refreshData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to create booking", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateBooking() {
        if (selectedBookingId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a booking to update", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        JOptionPane.showMessageDialog(this, "Update functionality can be extended", "Info", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void cancelBooking() {
        if (selectedBookingId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a booking to cancel", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (bookingService.cancelBooking(selectedBookingId)) {
            JOptionPane.showMessageDialog(this, "Booking cancelled successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            refreshData();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to cancel booking", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deleteBooking() {
        if (selectedBookingId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a booking to delete", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this booking?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            // Note: BookingService doesn't have delete, so we cancel it
            if (bookingService.cancelBooking(selectedBookingId)) {
                JOptionPane.showMessageDialog(this, "Booking cancelled successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                refreshData();
            }
        }
    }
    
    private void clearForm() {
        passengerCombo.setSelectedIndex(0);
        flightCombo.setSelectedIndex(0);
        seatField.setText("");
        priceField.setText("");
        statusCombo.setSelectedIndex(0);
        selectedBookingId = -1;
    }
}
