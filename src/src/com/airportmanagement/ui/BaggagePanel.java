package com.airportmanagement.ui;

import com.airportmanagement.model.Baggage;
import com.airportmanagement.service.BaggageService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

public class BaggagePanel extends JPanel {
    private BaggageService baggageService;
    private JTable baggageTable;
    private DefaultTableModel tableModel;
    private JTextField bookingIdField, weightField, tagField;
    private JComboBox<String> statusCombo;
    private JButton addButton, updateButton, trackButton, refreshButton;
    
    public BaggagePanel() {
        this.baggageService = new BaggageService();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initializeComponents();
        setupLayout();
        refreshData();
    }
    
    private void initializeComponents() {
        String[] columns = {"ID", "Booking ID", "Baggage Tag", "Weight (kg)", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        baggageTable = new JTable(tableModel);
        
        bookingIdField = new JTextField(15);
        weightField = new JTextField(15);
        tagField = new JTextField(15);
        statusCombo = new JComboBox<>(new String[]{"CHECKED_IN", "LOADED", "IN_TRANSIT", "DELIVERED", "LOST"});
        
        addButton = new JButton("Register Baggage");
        updateButton = new JButton("Update Status");
        trackButton = new JButton("Track Baggage");
        refreshButton = new JButton("Refresh");
        
        addButton.addActionListener(e -> registerBaggage());
        updateButton.addActionListener(e -> updateStatus());
        trackButton.addActionListener(e -> trackBaggage());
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
        formPanel.add(new JLabel("Weight (kg):"), gbc);
        gbc.gridx = 1;
        formPanel.add(weightField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Baggage Tag:"), gbc);
        gbc.gridx = 1;
        formPanel.add(tagField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1;
        formPanel.add(statusCombo, gbc);
        
        formPanel.setBorder(BorderFactory.createTitledBorder("Baggage Information"));
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(trackButton);
        buttonPanel.add(refreshButton);
        
        JScrollPane scrollPane = new JScrollPane(baggageTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Baggage Records"));
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private void refreshData() {
        tableModel.setRowCount(0);
        List<Baggage> baggageList = baggageService.getBaggageByBooking(0); // This will need adjustment
        // For now, show message
    }
    
    private void registerBaggage() {
        try {
            int bookingId = Integer.parseInt(bookingIdField.getText().trim());
            double weight = Double.parseDouble(weightField.getText().trim());
            
            Baggage baggage = baggageService.registerBaggage(bookingId, BigDecimal.valueOf(weight));
            if (baggage != null) {
                JOptionPane.showMessageDialog(this, 
                    "Baggage registered!\nTag: " + baggage.getBaggageTag(), 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                bookingIdField.setText("");
                weightField.setText("");
                refreshData();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateStatus() {
        String tag = tagField.getText().trim();
        if (tag.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter baggage tag", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Baggage baggage = baggageService.trackBaggage(tag);
        if (baggage != null) {
            String status = (String) statusCombo.getSelectedItem();
            if (baggageService.updateBaggageStatus(baggage.getBaggageId(), status)) {
                JOptionPane.showMessageDialog(this, "Status updated!", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshData();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Baggage not found", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void trackBaggage() {
        String tag = tagField.getText().trim();
        if (tag.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter baggage tag", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Baggage baggage = baggageService.trackBaggage(tag);
        if (baggage != null) {
            JOptionPane.showMessageDialog(this, 
                "Baggage Found!\nTag: " + baggage.getBaggageTag() + 
                "\nStatus: " + baggage.getStatus() + 
                "\nWeight: " + baggage.getWeightKg() + " kg", 
                "Baggage Information", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Baggage not found", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}


