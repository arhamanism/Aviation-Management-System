package com.airportmanagement.ui;

import com.airportmanagement.model.Aircraft;
import com.airportmanagement.service.AircraftService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AircraftPanel extends JPanel {
    private AircraftService aircraftService;
    private JTable aircraftTable;
    private DefaultTableModel tableModel;
    private JTextField regNumberField, modelField, capacityField;
    private JComboBox<String> statusCombo;
    private JButton addButton, updateButton, deleteButton, refreshButton;
    private int selectedAircraftId = -1;
    
    public AircraftPanel() {
        this.aircraftService = new AircraftService();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initializeComponents();
        setupLayout();
        refreshData();
    }
    
    private void initializeComponents() {
        String[] columns = {"ID", "Registration #", "Model", "Capacity", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        aircraftTable = new JTable(tableModel);
        aircraftTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        aircraftTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = aircraftTable.getSelectedRow();
                if (row >= 0) {
                    selectedAircraftId = (Integer) tableModel.getValueAt(row, 0);
                    loadAircraftData(selectedAircraftId);
                }
            }
        });
        
        regNumberField = new JTextField(15);
        modelField = new JTextField(15);
        capacityField = new JTextField(15);
        statusCombo = new JComboBox<>(new String[]{"ACTIVE", "MAINTENANCE", "RETIRED"});
        
        addButton = new JButton("Add Aircraft");
        updateButton = new JButton("Update Aircraft");
        deleteButton = new JButton("Delete Aircraft");
        refreshButton = new JButton("Refresh");
        
        addButton.addActionListener(e -> addAircraft());
        updateButton.addActionListener(e -> updateAircraft());
        deleteButton.addActionListener(e -> deleteAircraft());
        refreshButton.addActionListener(e -> refreshData());
    }
    
    private void setupLayout() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Registration #:"), gbc);
        gbc.gridx = 1;
        formPanel.add(regNumberField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Model:"), gbc);
        gbc.gridx = 1;
        formPanel.add(modelField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Capacity:"), gbc);
        gbc.gridx = 1;
        formPanel.add(capacityField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1;
        formPanel.add(statusCombo, gbc);
        
        formPanel.setBorder(BorderFactory.createTitledBorder("Aircraft Information"));
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        
        JScrollPane scrollPane = new JScrollPane(aircraftTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Aircraft List"));
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private void refreshData() {
        tableModel.setRowCount(0);
        List<Aircraft> aircrafts = aircraftService.getAllAircraft();
        for (Aircraft a : aircrafts) {
            tableModel.addRow(new Object[]{
                a.getAircraftId(),
                a.getRegistrationNumber(),
                a.getModel(),
                a.getCapacity(),
                a.getStatus()
            });
        }
    }
    
    private void loadAircraftData(int aircraftId) {
        Aircraft aircraft = aircraftService.getAircraftById(aircraftId);
        if (aircraft != null) {
            regNumberField.setText(aircraft.getRegistrationNumber());
            modelField.setText(aircraft.getModel());
            capacityField.setText(String.valueOf(aircraft.getCapacity()));
            statusCombo.setSelectedItem(aircraft.getStatus());
        }
    }
    
    private void addAircraft() {
        try {
            String regNumber = regNumberField.getText().trim();
            String model = modelField.getText().trim();
            int capacity = Integer.parseInt(capacityField.getText().trim());
            String status = (String) statusCombo.getSelectedItem();
            
            Aircraft aircraft = aircraftService.createAircraft(regNumber, model, capacity, status);
            if (aircraft != null) {
                JOptionPane.showMessageDialog(this, "Aircraft added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                refreshData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add aircraft", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateAircraft() {
        if (selectedAircraftId == -1) {
            JOptionPane.showMessageDialog(this, "Please select an aircraft to update", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            Aircraft aircraft = aircraftService.getAircraftById(selectedAircraftId);
            if (aircraft == null) {
                JOptionPane.showMessageDialog(this, "Aircraft not found", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            aircraft.setRegistrationNumber(regNumberField.getText().trim());
            aircraft.setModel(modelField.getText().trim());
            aircraft.setCapacity(Integer.parseInt(capacityField.getText().trim()));
            aircraft.setStatus((String) statusCombo.getSelectedItem());
            
            Aircraft updated = aircraftService.updateAircraft(aircraft);
            if (updated != null) {
                JOptionPane.showMessageDialog(this, "Aircraft updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update aircraft", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deleteAircraft() {
        if (selectedAircraftId == -1) {
            JOptionPane.showMessageDialog(this, "Please select an aircraft to delete", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this aircraft?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (aircraftService.deleteAircraft(selectedAircraftId)) {
                JOptionPane.showMessageDialog(this, "Aircraft deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                refreshData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete aircraft", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void clearForm() {
        regNumberField.setText("");
        modelField.setText("");
        capacityField.setText("");
        statusCombo.setSelectedIndex(0);
        selectedAircraftId = -1;
    }
}
