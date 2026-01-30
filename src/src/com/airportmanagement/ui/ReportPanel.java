package com.airportmanagement.ui;

import com.airportmanagement.service.ReportService;

import javax.swing.*;
import java.awt.*;
import java.sql.Timestamp;

public class ReportPanel extends JPanel {
    private ReportService reportService;
    
    public ReportPanel() {
        this.reportService = new ReportService();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel reportPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        JTextArea reportArea = new JTextArea(20, 50);
        reportArea.setEditable(false);
        reportArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        
        JButton generateButton = new JButton("Generate Reports");
        generateButton.addActionListener(e -> {
            StringBuilder report = new StringBuilder();
            report.append("=== AIRPORT MANAGEMENT REPORTS ===\n\n");
            report.append("Total Passengers: ").append(reportService.getTotalPassengerCount()).append("\n");
            report.append("Total Bookings: ").append(reportService.getTotalBookings()).append("\n");
            report.append("Confirmed Bookings: ").append(reportService.getConfirmedBookings()).append("\n");
            report.append("Cancellations: ").append(reportService.getCancellationCount()).append("\n\n");
            report.append("Baggage Statistics:\n");
            report.append("  Loaded: ").append(reportService.getBaggageCountByStatus("LOADED")).append("\n");
            report.append("  Delivered: ").append(reportService.getBaggageCountByStatus("DELIVERED")).append("\n");
            report.append("  In Transit: ").append(reportService.getBaggageCountByStatus("IN_TRANSIT")).append("\n");
            report.append("  Lost: ").append(reportService.getBaggageCountByStatus("LOST")).append("\n");
            
            reportArea.setText(report.toString());
        });
        
        gbc.gridx = 0; gbc.gridy = 0;
        reportPanel.add(new JLabel("Reports & Analytics"), gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        reportPanel.add(new JScrollPane(reportArea), gbc);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(generateButton);
        
        add(reportPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}




