package com.airportmanagement.ui;

import com.airportmanagement.service.FlightStatusService;

import javax.swing.*;
import java.awt.*;
import java.sql.Timestamp;

public class FlightStatusPanel extends JPanel {
    private FlightStatusService flightStatusService;
    
    public FlightStatusPanel() {
        this.flightStatusService = new FlightStatusService();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        JTextField flightIdField = new JTextField(15);
        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"ON_TIME", "DELAYED", "BOARDING", "IN_FLIGHT", "LANDED", "CANCELLED"});
        JTextArea reasonArea = new JTextArea(3, 20);
        reasonArea.setLineWrap(true);
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Flight ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(flightIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1;
        formPanel.add(statusCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Delay Reason:"), gbc);
        gbc.gridx = 1;
        formPanel.add(new JScrollPane(reasonArea), gbc);
        
        JButton updateButton = new JButton("Update Status");
        updateButton.addActionListener(e -> {
            try {
                int flightId = Integer.parseInt(flightIdField.getText().trim());
                String status = (String) statusCombo.getSelectedItem();
                String reason = reasonArea.getText().trim();
                
                var flightStatus = flightStatusService.updateFlightStatus(flightId, status, null, null, reason);
                if (flightStatus != null) {
                    JOptionPane.showMessageDialog(this, "Flight status updated!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    flightIdField.setText("");
                    reasonArea.setText("");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        formPanel.setBorder(BorderFactory.createTitledBorder("Flight Status Update"));
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(updateButton);
        
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}




