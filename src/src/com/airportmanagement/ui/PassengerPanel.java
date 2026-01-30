package com.airportmanagement.ui;

import com.airportmanagement.model.Passenger;
import com.airportmanagement.service.PassengerService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.List;

public class PassengerPanel extends JPanel {
    private PassengerService passengerService;
    private JTable passengerTable;
    private DefaultTableModel tableModel;
    private JTextField firstNameField, lastNameField, emailField, phoneField, passportField, dobField;
    private JButton addButton, updateButton, deleteButton, refreshButton;
    private int selectedPassengerId = -1;
    
    public PassengerPanel() {
        this.passengerService = new PassengerService();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initializeComponents();
        setupLayout();
        refreshData();
    }
    
    private void initializeComponents() {
        String[] columns = {"ID", "First Name", "Last Name", "Email", "Phone", "Passport", "Date of Birth"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        passengerTable = new JTable(tableModel);
        passengerTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        passengerTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = passengerTable.getSelectedRow();
                if (row >= 0) {
                    selectedPassengerId = (Integer) tableModel.getValueAt(row, 0);
                    loadPassengerData(selectedPassengerId);
                }
            }
        });
        
        firstNameField = new JTextField(15);
        lastNameField = new JTextField(15);
        emailField = new JTextField(15);
        phoneField = new JTextField(15);
        passportField = new JTextField(15);
        dobField = new JTextField(15);
        dobField.setToolTipText("Format: yyyy-MM-dd");
        
        addButton = new JButton("Add Passenger");
        updateButton = new JButton("Update Passenger");
        deleteButton = new JButton("Delete Passenger");
        refreshButton = new JButton("Refresh");
        
        addButton.addActionListener(e -> addPassenger());
        updateButton.addActionListener(e -> updatePassenger());
        deleteButton.addActionListener(e -> deletePassenger());
        refreshButton.addActionListener(e -> refreshData());
    }
    
    private void setupLayout() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("First Name:"), gbc);
        gbc.gridx = 1;
        formPanel.add(firstNameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Last Name:"), gbc);
        gbc.gridx = 1;
        formPanel.add(lastNameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        formPanel.add(emailField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        formPanel.add(phoneField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Passport #:"), gbc);
        gbc.gridx = 1;
        formPanel.add(passportField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(new JLabel("Date of Birth:"), gbc);
        gbc.gridx = 1;
        formPanel.add(dobField, gbc);
        
        formPanel.setBorder(BorderFactory.createTitledBorder("Passenger Information"));
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        
        JScrollPane scrollPane = new JScrollPane(passengerTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Passengers"));
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private void refreshData() {
        tableModel.setRowCount(0);
        List<Passenger> passengers = passengerService.getAllPassengers();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        
        for (Passenger p : passengers) {
            tableModel.addRow(new Object[]{
                p.getPassengerId(),
                p.getFirstName(),
                p.getLastName(),
                p.getEmail(),
                p.getPhone(),
                p.getPassportNumber(),
                p.getDateOfBirth() != null ? sdf.format(p.getDateOfBirth()) : ""
            });
        }
    }
    
    private void loadPassengerData(int passengerId) {
        Passenger passenger = passengerService.getPassengerById(passengerId);
        if (passenger != null) {
            firstNameField.setText(passenger.getFirstName());
            lastNameField.setText(passenger.getLastName());
            emailField.setText(passenger.getEmail());
            phoneField.setText(passenger.getPhone());
            passportField.setText(passenger.getPassportNumber());
            if (passenger.getDateOfBirth() != null) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                dobField.setText(sdf.format(passenger.getDateOfBirth()));
            }
        }
    }
    
    private void addPassenger() {
        try {
            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String passport = passportField.getText().trim();
            Date dob = dobField.getText().trim().isEmpty() ? null : Date.valueOf(dobField.getText().trim());
            
            Passenger passenger = passengerService.createPassenger(firstName, lastName, email, phone, passport, dob);
            if (passenger != null) {
                JOptionPane.showMessageDialog(this, "Passenger added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                refreshData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add passenger", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updatePassenger() {
        if (selectedPassengerId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a passenger to update", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            Passenger passenger = passengerService.getPassengerById(selectedPassengerId);
            if (passenger == null) {
                JOptionPane.showMessageDialog(this, "Passenger not found", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            passenger.setFirstName(firstNameField.getText().trim());
            passenger.setLastName(lastNameField.getText().trim());
            passenger.setEmail(emailField.getText().trim());
            passenger.setPhone(phoneField.getText().trim());
            passenger.setPassportNumber(passportField.getText().trim());
            if (!dobField.getText().trim().isEmpty()) {
                passenger.setDateOfBirth(Date.valueOf(dobField.getText().trim()));
            }
            
            Passenger updated = passengerService.updatePassenger(passenger);
            if (updated != null) {
                JOptionPane.showMessageDialog(this, "Passenger updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update passenger", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deletePassenger() {
        if (selectedPassengerId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a passenger to delete", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this passenger?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (passengerService.deletePassenger(selectedPassengerId)) {
                JOptionPane.showMessageDialog(this, "Passenger deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                refreshData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete passenger", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void clearForm() {
        firstNameField.setText("");
        lastNameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        passportField.setText("");
        dobField.setText("");
        selectedPassengerId = -1;
    }
}
