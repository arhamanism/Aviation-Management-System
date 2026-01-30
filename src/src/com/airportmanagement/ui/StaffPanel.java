package com.airportmanagement.ui;

import com.airportmanagement.model.Staff;
import com.airportmanagement.service.StaffService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.util.List;

public class StaffPanel extends JPanel {
    private StaffService staffService;
    private JTable staffTable;
    private DefaultTableModel tableModel;
    private JTextField firstNameField, lastNameField, emailField, phoneField, employeeIdField, hireDateField;
    private JComboBox<String> roleCombo, statusCombo;
    private JButton addButton, updateButton, deleteButton, refreshButton;
    private int selectedStaffId = -1;
    
    public StaffPanel() {
        this.staffService = new StaffService();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initializeComponents();
        setupLayout();
        refreshData();
    }
    
    private void initializeComponents() {
        String[] columns = {"ID", "Name", "Email", "Role", "Employee ID", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        staffTable = new JTable(tableModel);
        staffTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        staffTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = staffTable.getSelectedRow();
                if (row >= 0) {
                    selectedStaffId = (Integer) tableModel.getValueAt(row, 0);
                    loadStaffData(selectedStaffId);
                }
            }
        });
        
        firstNameField = new JTextField(15);
        lastNameField = new JTextField(15);
        emailField = new JTextField(15);
        phoneField = new JTextField(15);
        employeeIdField = new JTextField(15);
        hireDateField = new JTextField(15);
        hireDateField.setToolTipText("Format: yyyy-MM-dd");
        roleCombo = new JComboBox<>(new String[]{"PILOT", "CABIN_CREW", "GROUND_STAFF", "ADMIN"});
        statusCombo = new JComboBox<>(new String[]{"ACTIVE", "ON_LEAVE", "TERMINATED"});
        
        addButton = new JButton("Add Staff");
        updateButton = new JButton("Update Staff");
        deleteButton = new JButton("Delete Staff");
        refreshButton = new JButton("Refresh");
        
        addButton.addActionListener(e -> addStaff());
        updateButton.addActionListener(e -> updateStaff());
        deleteButton.addActionListener(e -> deleteStaff());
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
        formPanel.add(new JLabel("Employee ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(employeeIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(new JLabel("Role:"), gbc);
        gbc.gridx = 1;
        formPanel.add(roleCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 6;
        formPanel.add(new JLabel("Hire Date:"), gbc);
        gbc.gridx = 1;
        formPanel.add(hireDateField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 7;
        formPanel.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1;
        formPanel.add(statusCombo, gbc);
        
        formPanel.setBorder(BorderFactory.createTitledBorder("Staff Information"));
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        
        JScrollPane scrollPane = new JScrollPane(staffTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Staff List"));
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private void refreshData() {
        tableModel.setRowCount(0);
        List<Staff> staffList = staffService.getAllStaff();
        for (Staff s : staffList) {
            tableModel.addRow(new Object[]{
                s.getStaffId(),
                s.getFirstName() + " " + s.getLastName(),
                s.getEmail(),
                s.getRole(),
                s.getEmployeeId(),
                s.getStatus()
            });
        }
    }
    
    private void loadStaffData(int staffId) {
        Staff staff = staffService.getStaffById(staffId);
        if (staff != null) {
            firstNameField.setText(staff.getFirstName());
            lastNameField.setText(staff.getLastName());
            emailField.setText(staff.getEmail());
            phoneField.setText(staff.getPhone());
            employeeIdField.setText(staff.getEmployeeId());
            roleCombo.setSelectedItem(staff.getRole());
            statusCombo.setSelectedItem(staff.getStatus());
            if (staff.getHireDate() != null) {
                hireDateField.setText(staff.getHireDate().toString());
            }
        }
    }
    
    private void addStaff() {
        try {
            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String employeeId = employeeIdField.getText().trim();
            String role = (String) roleCombo.getSelectedItem();
            Date hireDate = Date.valueOf(hireDateField.getText().trim());
            String status = (String) statusCombo.getSelectedItem();
            
            Staff staff = staffService.createStaff(firstName, lastName, email, phone, role, employeeId, hireDate, status);
            if (staff != null) {
                JOptionPane.showMessageDialog(this, "Staff added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                refreshData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add staff", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateStaff() {
        if (selectedStaffId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a staff member to update", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            Staff staff = staffService.getStaffById(selectedStaffId);
            if (staff == null) {
                JOptionPane.showMessageDialog(this, "Staff not found", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            staff.setFirstName(firstNameField.getText().trim());
            staff.setLastName(lastNameField.getText().trim());
            staff.setEmail(emailField.getText().trim());
            staff.setPhone(phoneField.getText().trim());
            staff.setRole((String) roleCombo.getSelectedItem());
            staff.setStatus((String) statusCombo.getSelectedItem());
            
            Staff updated = staffService.updateStaff(staff);
            if (updated != null) {
                JOptionPane.showMessageDialog(this, "Staff updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshData();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deleteStaff() {
        if (selectedStaffId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a staff member to delete", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this staff member?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (staffService.deleteStaff(selectedStaffId)) {
                JOptionPane.showMessageDialog(this, "Staff deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                refreshData();
            }
        }
    }
    
    private void clearForm() {
        firstNameField.setText("");
        lastNameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        employeeIdField.setText("");
        hireDateField.setText("");
        roleCombo.setSelectedIndex(0);
        statusCombo.setSelectedIndex(0);
        selectedStaffId = -1;
    }
}


