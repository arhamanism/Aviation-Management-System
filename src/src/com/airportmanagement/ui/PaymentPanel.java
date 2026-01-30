package com.airportmanagement.ui;

import com.airportmanagement.model.Payment;
import com.airportmanagement.service.PaymentService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

public class PaymentPanel extends JPanel {
    private PaymentService paymentService;
    private JTable paymentTable;
    private DefaultTableModel tableModel;
    
    public PaymentPanel() {
        this.paymentService = new PaymentService();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        String[] columns = {"ID", "Booking ID", "Amount", "Method", "Status", "Transaction ID"};
        tableModel = new DefaultTableModel(columns, 0);
        paymentTable = new JTable(tableModel);
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        JTextField bookingIdField = new JTextField(15);
        JTextField amountField = new JTextField(15);
        JComboBox<String> methodCombo = new JComboBox<>(new String[]{"CREDIT_CARD", "DEBIT_CARD", "CASH", "ONLINE"});
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Booking ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(bookingIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Amount:"), gbc);
        gbc.gridx = 1;
        formPanel.add(amountField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Payment Method:"), gbc);
        gbc.gridx = 1;
        formPanel.add(methodCombo, gbc);
        
        JButton processButton = new JButton("Process Payment");
        processButton.addActionListener(e -> {
            try {
                int bookingId = Integer.parseInt(bookingIdField.getText().trim());
                BigDecimal amount = new BigDecimal(amountField.getText().trim());
                String method = (String) methodCombo.getSelectedItem();
                
                Payment payment = paymentService.processPayment(bookingId, amount, method);
                if (payment != null) {
                    JOptionPane.showMessageDialog(this, 
                        "Payment processed!\nTransaction ID: " + payment.getTransactionId(), 
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                    bookingIdField.setText("");
                    amountField.setText("");
                    refreshData();
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshData());
        
        formPanel.setBorder(BorderFactory.createTitledBorder("Payment Processing"));
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(processButton);
        buttonPanel.add(refreshButton);
        
        add(formPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(new JScrollPane(paymentTable), BorderLayout.SOUTH);
        
        refreshData();
    }
    
    private void refreshData() {
        tableModel.setRowCount(0);
        // Note: PaymentService doesn't have getAll, so this is a placeholder
    }
}




