package com.airportmanagement.ui;

import com.airportmanagement.model.Gate;
import com.airportmanagement.model.Terminal;
import com.airportmanagement.service.GateService;
import com.airportmanagement.service.TerminalService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TerminalGatePanel extends JPanel {
    private TerminalService terminalService;
    private GateService gateService;
    private JTabbedPane tabbedPane;
    
    public TerminalGatePanel() {
        this.terminalService = new TerminalService();
        this.gateService = new GateService();
        setLayout(new BorderLayout());
        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Terminals", createTerminalPanel());
        tabbedPane.addTab("Gates", createGatePanel());
        add(tabbedPane);
    }
    
    private JPanel createTerminalPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        String[] columns = {"ID", "Terminal Name", "Capacity", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        
        JTextField nameField = new JTextField(15);
        JTextField capacityField = new JTextField(15);
        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"OPERATIONAL", "MAINTENANCE", "CLOSED"});
        
        JButton addButton = new JButton("Add Terminal");
        addButton.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                int capacity = Integer.parseInt(capacityField.getText().trim());
                String status = (String) statusCombo.getSelectedItem();
                Terminal terminal = terminalService.createTerminal(name, capacity, status);
                if (terminal != null) {
                    JOptionPane.showMessageDialog(this, "Terminal added!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    nameField.setText("");
                    capacityField.setText("");
                    refreshTerminalTable(model);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Terminal Name:"), gbc);
        gbc.gridx = 1;
        formPanel.add(nameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Capacity:"), gbc);
        gbc.gridx = 1;
        formPanel.add(capacityField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1;
        formPanel.add(statusCombo, gbc);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addButton);
        
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);
        panel.add(new JScrollPane(table), BorderLayout.SOUTH);
        
        refreshTerminalTable(model);
        return panel;
    }
    
    private JPanel createGatePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        String[] columns = {"ID", "Gate Number", "Terminal ID", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        
        JTextField gateNumberField = new JTextField(15);
        JTextField terminalIdField = new JTextField(15);
        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"AVAILABLE", "OCCUPIED", "MAINTENANCE"});
        
        JButton addButton = new JButton("Add Gate");
        addButton.addActionListener(e -> {
            try {
                String gateNumber = gateNumberField.getText().trim();
                int terminalId = Integer.parseInt(terminalIdField.getText().trim());
                String status = (String) statusCombo.getSelectedItem();
                Gate gate = gateService.createGate(gateNumber, terminalId, status);
                if (gate != null) {
                    JOptionPane.showMessageDialog(this, "Gate added!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    gateNumberField.setText("");
                    terminalIdField.setText("");
                    refreshGateTable(model);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Gate Number:"), gbc);
        gbc.gridx = 1;
        formPanel.add(gateNumberField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Terminal ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(terminalIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1;
        formPanel.add(statusCombo, gbc);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addButton);
        
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);
        panel.add(new JScrollPane(table), BorderLayout.SOUTH);
        
        refreshGateTable(model);
        return panel;
    }
    
    private void refreshTerminalTable(DefaultTableModel model) {
        model.setRowCount(0);
        List<Terminal> terminals = terminalService.getAllTerminals();
        for (Terminal t : terminals) {
            model.addRow(new Object[]{t.getTerminalId(), t.getTerminalName(), t.getCapacity(), t.getStatus()});
        }
    }
    
    private void refreshGateTable(DefaultTableModel model) {
        model.setRowCount(0);
        List<Gate> gates = gateService.getAllGates();
        for (Gate g : gates) {
            model.addRow(new Object[]{g.getGateId(), g.getGateNumber(), g.getTerminalId(), g.getStatus()});
        }
    }
}


