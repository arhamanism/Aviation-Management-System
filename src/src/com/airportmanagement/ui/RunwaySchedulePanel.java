package com.airportmanagement.ui;

import com.airportmanagement.model.RunwaySchedule;
import com.airportmanagement.service.RunwayScheduleService;

import javax.swing.*;
import java.awt.*;
import java.sql.Timestamp;

public class RunwaySchedulePanel extends JPanel {
    private RunwayScheduleService runwayScheduleService;
    
    public RunwaySchedulePanel() {
        this.runwayScheduleService = new RunwayScheduleService();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        JTextField flightIdField = new JTextField(15);
        JTextField runwayField = new JTextField(15);
        JTextField timeField = new JTextField(15);
        timeField.setToolTipText("Format: yyyy-MM-dd HH:mm");
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Flight ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(flightIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Runway Number:"), gbc);
        gbc.gridx = 1;
        formPanel.add(runwayField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Scheduled Time:"), gbc);
        gbc.gridx = 1;
        formPanel.add(timeField, gbc);
        
        JButton scheduleButton = new JButton("Schedule Runway");
        scheduleButton.addActionListener(e -> {
            try {
                int flightId = Integer.parseInt(flightIdField.getText().trim());
                String runway = runwayField.getText().trim();
                Timestamp time = Timestamp.valueOf(timeField.getText().trim() + ":00");
                
                RunwaySchedule schedule = runwayScheduleService.scheduleRunway(flightId, runway, time);
                if (schedule != null) {
                    JOptionPane.showMessageDialog(this, "Runway scheduled!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    flightIdField.setText("");
                    runwayField.setText("");
                    timeField.setText("");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        formPanel.setBorder(BorderFactory.createTitledBorder("Runway Scheduling"));
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(scheduleButton);
        
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}


