package com.airportmanagement.ui.components;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public abstract class BasePanel extends JPanel {
    protected JTable dataTable;
    protected DefaultTableModel tableModel;
    protected JScrollPane scrollPane;
    
    public BasePanel() {
        setLayout(new BorderLayout());
        initializeComponents();
    }
    
    protected void initializeComponents() {
        // Create table
        tableModel = new DefaultTableModel();
        dataTable = new JTable(tableModel);
        dataTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        dataTable.setRowHeight(25);
        dataTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        scrollPane = new JScrollPane(dataTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Data"));
        
        add(scrollPane, BorderLayout.CENTER);
    }
    
    protected void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }
    
    protected void showError(String message) {
        showMessage(message, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    protected void showSuccess(String message) {
        showMessage(message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    protected int showConfirm(String message, String title) {
        return JOptionPane.showConfirmDialog(this, message, title, 
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
    }
    
    protected void clearTable() {
        tableModel.setRowCount(0);
        tableModel.setColumnCount(0);
    }
    
    protected abstract void refreshData();
}


