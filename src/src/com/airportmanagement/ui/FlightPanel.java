package com.airportmanagement.ui;

import com.airportmanagement.model.Aircraft;
import com.airportmanagement.model.Flight;
import com.airportmanagement.model.Gate;
import com.airportmanagement.service.AircraftService;
import com.airportmanagement.service.FlightService;
import com.airportmanagement.service.GateService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.List;

public class FlightPanel extends JPanel {
    private FlightService flightService;
    private AircraftService aircraftService;
    private GateService gateService;
    
    private JTable flightTable;
    private DefaultTableModel tableModel;
    private JTextField flightNumberField, originField, destinationField;
    private JComboBox<String> aircraftCombo, gateCombo, statusCombo;
    private JTextField departureField, arrivalField;
    private JButton addButton, updateButton, deleteButton, refreshButton, cancelButton;
    private JLabel selectedIdLabel;
    private int selectedFlightId = -1;
    
    public FlightPanel() {
        this.flightService = new FlightService();
        this.aircraftService = new AircraftService();
        this.gateService = new GateService();
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        initializeComponents();
        setupLayout();
        refreshData();
    }
    
    private void initializeComponents() {
        // Table
        String[] columns = {"ID", "Flight #", "Aircraft", "Origin", "Destination", 
                           "Departure", "Arrival", "Gate", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        flightTable = new JTable(tableModel);
        flightTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        flightTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = flightTable.getSelectedRow();
                if (row >= 0) {
                    selectedFlightId = (Integer) tableModel.getValueAt(row, 0);
                    loadFlightData(selectedFlightId);
                }
            }
        });
        
        // Form fields
        flightNumberField = new JTextField(15);
        originField = new JTextField(15);
        destinationField = new JTextField(15);
        departureField = new JTextField(15);
        arrivalField = new JTextField(15);
        departureField.setToolTipText("Format: yyyy-MM-dd HH:mm");
        arrivalField.setToolTipText("Format: yyyy-MM-dd HH:mm");
        
        aircraftCombo = new JComboBox<>();
        gateCombo = new JComboBox<>();
        statusCombo = new JComboBox<>(new String[]{"SCHEDULED", "DELAYED", "BOARDING", "IN_FLIGHT", "LANDED", "CANCELLED"});
        
        // Buttons
        addButton = new JButton("Add Flight");
        updateButton = new JButton("Update Flight");
        deleteButton = new JButton("Delete Flight");
        cancelButton = new JButton("Cancel Flight");
        refreshButton = new JButton("Refresh");
        
        selectedIdLabel = new JLabel("No flight selected");
        
        // Load combos
        loadAircraftCombo();
        loadGateCombo();
        
        // Add listeners
        addButton.addActionListener(e -> addFlight());
        updateButton.addActionListener(e -> updateFlight());
        deleteButton.addActionListener(e -> deleteFlight());
        cancelButton.addActionListener(e -> cancelFlight());
        refreshButton.addActionListener(e -> refreshData());
    }
    
    private void setupLayout() {
        // Top panel - Form
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Flight Number:"), gbc);
        gbc.gridx = 1;
        formPanel.add(flightNumberField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Aircraft:"), gbc);
        gbc.gridx = 1;
        formPanel.add(aircraftCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Origin:"), gbc);
        gbc.gridx = 1;
        formPanel.add(originField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Destination:"), gbc);
        gbc.gridx = 1;
        formPanel.add(destinationField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Departure:"), gbc);
        gbc.gridx = 1;
        formPanel.add(departureField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(new JLabel("Arrival:"), gbc);
        gbc.gridx = 1;
        formPanel.add(arrivalField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 6;
        formPanel.add(new JLabel("Gate:"), gbc);
        gbc.gridx = 1;
        formPanel.add(gateCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 7;
        formPanel.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1;
        formPanel.add(statusCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 8;
        gbc.gridwidth = 2;
        formPanel.add(selectedIdLabel, gbc);
        
        formPanel.setBorder(BorderFactory.createTitledBorder("Flight Information"));
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(cancelButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        
        // Center panel - Table
        JScrollPane scrollPane = new JScrollPane(flightTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Flights"));
        
        // Layout
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private void loadAircraftCombo() {
        aircraftCombo.removeAllItems();
        aircraftCombo.addItem("-- Select Aircraft --");
        List<Aircraft> aircrafts = aircraftService.getAllAircraft();
        for (Aircraft a : aircrafts) {
            aircraftCombo.addItem(a.getAircraftId() + " - " + a.getRegistrationNumber() + " (" + a.getModel() + ")");
        }
    }
    
    private void loadGateCombo() {
        gateCombo.removeAllItems();
        gateCombo.addItem("-- No Gate --");
        List<Gate> gates = gateService.getAllGates();
        for (Gate g : gates) {
            gateCombo.addItem(g.getGateId() + " - " + g.getGateNumber());
        }
    }
    
    private void refreshData() {
        tableModel.setRowCount(0);
        List<Flight> flights = flightService.getAllFlights();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        
        for (Flight f : flights) {
            Aircraft ac = aircraftService.getAircraftById(f.getAircraftId());
            String aircraftInfo = ac != null ? ac.getRegistrationNumber() : "N/A";
            String gateInfo = f.getGateId() != null ? gateService.getGateById(f.getGateId()).getGateNumber() : "N/A";
            
            tableModel.addRow(new Object[]{
                f.getFlightId(),
                f.getFlightNumber(),
                aircraftInfo,
                f.getOrigin(),
                f.getDestination(),
                sdf.format(f.getScheduledDeparture()),
                sdf.format(f.getScheduledArrival()),
                gateInfo,
                f.getStatus()
            });
        }
        loadAircraftCombo();
        loadGateCombo();
    }
    
    private void loadFlightData(int flightId) {
        Flight flight = flightService.getFlightById(flightId);
        if (flight != null) {
            selectedIdLabel.setText("Selected Flight ID: " + flightId);
            flightNumberField.setText(flight.getFlightNumber());
            originField.setText(flight.getOrigin());
            destinationField.setText(flight.getDestination());
            
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            departureField.setText(sdf.format(flight.getScheduledDeparture()));
            arrivalField.setText(sdf.format(flight.getScheduledArrival()));
            
            // Set aircraft combo
            for (int i = 0; i < aircraftCombo.getItemCount(); i++) {
                if (aircraftCombo.getItemAt(i).toString().startsWith(flight.getAircraftId() + " -")) {
                    aircraftCombo.setSelectedIndex(i);
                    break;
                }
            }
            
            // Set gate combo
            if (flight.getGateId() != null) {
                for (int i = 0; i < gateCombo.getItemCount(); i++) {
                    if (gateCombo.getItemAt(i).toString().startsWith(flight.getGateId() + " -")) {
                        gateCombo.setSelectedIndex(i);
                        break;
                    }
                }
            } else {
                gateCombo.setSelectedIndex(0);
            }
            
            statusCombo.setSelectedItem(flight.getStatus());
        }
    }
    
    private void addFlight() {
        try {
            String flightNumber = flightNumberField.getText().trim();
            if (flightNumber.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Flight number is required", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String aircraftStr = (String) aircraftCombo.getSelectedItem();
            if (aircraftStr == null || aircraftStr.equals("-- Select Aircraft --")) {
                JOptionPane.showMessageDialog(this, "Please select an aircraft", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int aircraftId = Integer.parseInt(aircraftStr.split(" -")[0]);
            
            String origin = originField.getText().trim();
            String destination = destinationField.getText().trim();
            
            Timestamp departure = Timestamp.valueOf(departureField.getText().trim() + ":00");
            Timestamp arrival = Timestamp.valueOf(arrivalField.getText().trim() + ":00");
            
            Integer gateId = null;
            String gateStr = (String) gateCombo.getSelectedItem();
            if (gateStr != null && !gateStr.equals("-- No Gate --")) {
                gateId = Integer.parseInt(gateStr.split(" -")[0]);
            }
            
            String status = (String) statusCombo.getSelectedItem();
            
            Flight flight = new Flight(flightNumber, aircraftId, origin, destination, departure, arrival, gateId, status);
            Flight created = flightService.createFlight(flight);
            
            if (created != null) {
                JOptionPane.showMessageDialog(this, "Flight created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                refreshData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to create flight", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateFlight() {
        if (selectedFlightId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a flight to update", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            Flight flight = flightService.getFlightById(selectedFlightId);
            if (flight == null) {
                JOptionPane.showMessageDialog(this, "Flight not found", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            flight.setFlightNumber(flightNumberField.getText().trim());
            flight.setOrigin(originField.getText().trim());
            flight.setDestination(destinationField.getText().trim());
            flight.setScheduledDeparture(Timestamp.valueOf(departureField.getText().trim() + ":00"));
            flight.setScheduledArrival(Timestamp.valueOf(arrivalField.getText().trim() + ":00"));
            flight.setStatus((String) statusCombo.getSelectedItem());
            
            String gateStr = (String) gateCombo.getSelectedItem();
            if (gateStr != null && !gateStr.equals("-- No Gate --")) {
                flight.setGateId(Integer.parseInt(gateStr.split(" -")[0]));
            } else {
                flight.setGateId(null);
            }
            
            String aircraftStr = (String) aircraftCombo.getSelectedItem();
            if (aircraftStr != null && !aircraftStr.equals("-- Select Aircraft --")) {
                flight.setAircraftId(Integer.parseInt(aircraftStr.split(" -")[0]));
            }
            
            Flight updated = flightService.updateFlight(flight);
            if (updated != null) {
                JOptionPane.showMessageDialog(this, "Flight updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update flight", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deleteFlight() {
        if (selectedFlightId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a flight to delete", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this flight?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            // Note: FlightService doesn't have delete, so we'll cancel it instead
            if (flightService.cancelFlight(selectedFlightId)) {
                JOptionPane.showMessageDialog(this, "Flight cancelled successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                refreshData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to cancel flight", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void cancelFlight() {
        if (selectedFlightId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a flight to cancel", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (flightService.cancelFlight(selectedFlightId)) {
            JOptionPane.showMessageDialog(this, "Flight cancelled successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            refreshData();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to cancel flight", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearForm() {
        flightNumberField.setText("");
        originField.setText("");
        destinationField.setText("");
        departureField.setText("");
        arrivalField.setText("");
        aircraftCombo.setSelectedIndex(0);
        gateCombo.setSelectedIndex(0);
        statusCombo.setSelectedIndex(0);
        selectedIdLabel.setText("No flight selected");
        selectedFlightId = -1;
    }
}


