package com.airportmanagement.ui;

import com.airportmanagement.model.SecurityLog;
import com.airportmanagement.service.SecurityLogService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SecurityLogPanel extends JPanel {
    private SecurityLogService securityLogService;
    private JTable logTable;
    private DefaultTableModel tableModel;
    
    public SecurityLogPanel() {
        this.securityLogService = new SecurityLogService();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        String[] columns = {"ID", "Passenger ID", "Staff ID", "Type", "Status", "Time"};
        tableModel = new DefaultTableModel(columns, 0);
        logTable = new JTable(tableModel);
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        JComboBox<String> typeCombo = new JComboBox<>(new String[]{"PASSENGER", "STAFF", "VISITOR"});
        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"APPROVED", "DENIED", "PENDING"});
        JTextArea notesArea = new JTextArea(3, 20);
        notesArea.setLineWrap(true);
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Clearance Type:"), gbc);
        gbc.gridx = 1;
        formPanel.add(typeCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1;
        formPanel.add(statusCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Notes:"), gbc);
        gbc.gridx = 1;
        formPanel.add(new JScrollPane(notesArea), gbc);
        
        JButton logButton = new JButton("Log Security Check");
        logButton.addActionListener(e -> {
            try {
                String type = (String) typeCombo.getSelectedItem();
                String status = (String) statusCombo.getSelectedItem();
                String notes = notesArea.getText().trim();
                
                SecurityLog log = securityLogService.logSecurityCheck(null, null, type, status, notes);
                if (log != null) {
                    JOptionPane.showMessageDialog(this, "Security log created!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    notesArea.setText("");
                    refreshData();
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshData());
        
        formPanel.setBorder(BorderFactory.createTitledBorder("Security Clearance"));
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(logButton);
        buttonPanel.add(refreshButton);
        
        add(formPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(new JScrollPane(logTable), BorderLayout.SOUTH);
        
        refreshData();
    }
    
    private void refreshData() {
        tableModel.setRowCount(0);
        List<SecurityLog> logs = securityLogService.getSecurityLogs();
        for (SecurityLog log : logs) {
            tableModel.addRow(new Object[]{
                log.getLogId(),
                log.getPassengerId(),
                log.getStaffId(),
                log.getClearanceType(),
                log.getClearanceStatus(),
                log.getSecurityCheckTime()
            });
        }
    }
}




