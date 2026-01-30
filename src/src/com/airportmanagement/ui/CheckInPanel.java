package com.airportmanagement.ui;

import com.airportmanagement.model.CheckIn;
import com.airportmanagement.service.CheckInService;
import com.airportmanagement.service.BookingService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CheckInPanel extends JPanel {
    private CheckInService checkInService;
    private BookingService bookingService;
    private JTable checkInTable;
    private DefaultTableModel tableModel;
    private JTextField bookingIdField, seatField;
    private JButton checkInButton, refreshButton;
    
    public CheckInPanel() {
        this.checkInService = new CheckInService();
        this.bookingService = new BookingService();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initializeComponents();
        setupLayout();
        refreshData();
    }
    
    private void initializeComponents() {
        String[] columns = {"ID", "Booking ID", "Seat", "Boarding Pass", "Status", "Check-in Time"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        checkInTable = new JTable(tableModel);
        
        bookingIdField = new JTextField(15);
        seatField = new JTextField(15);
        checkInButton = new JButton("Check-in Passenger");
        refreshButton = new JButton("Refresh");
        
        checkInButton.addActionListener(e -> performCheckIn());
        refreshButton.addActionListener(e -> refreshData());
    }
    
    private void setupLayout() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Booking ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(bookingIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Seat Number:"), gbc);
        gbc.gridx = 1;
        formPanel.add(seatField, gbc);
        
        formPanel.setBorder(BorderFactory.createTitledBorder("Check-in Information"));
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(checkInButton);
        buttonPanel.add(refreshButton);
        
        JScrollPane scrollPane = new JScrollPane(checkInTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Check-ins"));
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private void refreshData() {
        tableModel.setRowCount(0);
        // Note: CheckInService doesn't have getAll, so we'll show a message
        JOptionPane.showMessageDialog(this, "Check-in data will be displayed here", "Info", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void performCheckIn() {
        try {
            int bookingId = Integer.parseInt(bookingIdField.getText().trim());
            String seat = seatField.getText().trim();
            
            CheckIn checkIn = checkInService.checkInPassenger(bookingId, seat);
            if (checkIn != null) {
                JOptionPane.showMessageDialog(this, 
                    "Check-in successful!\nBoarding Pass: " + checkIn.getBoardingPassNumber(), 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                bookingIdField.setText("");
                seatField.setText("");
                refreshData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to check-in passenger", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}


