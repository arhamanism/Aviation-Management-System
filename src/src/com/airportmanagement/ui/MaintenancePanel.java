package com.airportmanagement.ui;

import com.airportmanagement.model.Maintenance;
import com.airportmanagement.service.MaintenanceService;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.Timestamp;

public class MaintenancePanel extends JPanel {
    private MaintenanceService maintenanceService;
    
    public MaintenancePanel() {
        this.maintenanceService = new MaintenanceService();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        JTextField aircraftIdField = new JTextField(15);
        JComboBox<String> typeCombo = new JComboBox<>(new String[]{"ROUTINE", "REPAIR", "INSPECTION", "OVERHAUL"});
        JTextField scheduledDateField = new JTextField(15);
        scheduledDateField.setToolTipText("Format: yyyy-MM-dd HH:mm");
        JTextArea descArea = new JTextArea(3, 20);
        descArea.setLineWrap(true);
        JTextField costField = new JTextField(15);
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Aircraft ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(aircraftIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Maintenance Type:"), gbc);
        gbc.gridx = 1;
        formPanel.add(typeCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Scheduled Date:"), gbc);
        gbc.gridx = 1;
        formPanel.add(scheduledDateField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1;
        formPanel.add(new JScrollPane(descArea), gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Cost:"), gbc);
        gbc.gridx = 1;
        formPanel.add(costField, gbc);
        
        JButton scheduleButton = new JButton("Schedule Maintenance");
        scheduleButton.addActionListener(e -> {
            try {
                int aircraftId = Integer.parseInt(aircraftIdField.getText().trim());
                String type = (String) typeCombo.getSelectedItem();
                Timestamp scheduled = Timestamp.valueOf(scheduledDateField.getText().trim() + ":00");
                String desc = descArea.getText().trim();
                BigDecimal cost = costField.getText().trim().isEmpty() ? null : new BigDecimal(costField.getText().trim());
                
                Maintenance maintenance = maintenanceService.scheduleMaintenance(aircraftId, type, scheduled, desc, cost);
                if (maintenance != null) {
                    JOptionPane.showMessageDialog(this, "Maintenance scheduled!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    aircraftIdField.setText("");
                    scheduledDateField.setText("");
                    descArea.setText("");
                    costField.setText("");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        formPanel.setBorder(BorderFactory.createTitledBorder("Maintenance Scheduling"));
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(scheduleButton);
        
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}




