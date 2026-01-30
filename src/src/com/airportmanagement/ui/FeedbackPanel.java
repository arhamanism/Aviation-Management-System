package com.airportmanagement.ui;

import com.airportmanagement.model.Feedback;
import com.airportmanagement.service.FeedbackService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FeedbackPanel extends JPanel {
    private FeedbackService feedbackService;
    private JTable feedbackTable;
    private DefaultTableModel tableModel;
    
    public FeedbackPanel() {
        this.feedbackService = new FeedbackService();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        String[] columns = {"ID", "Type", "Rating", "Status", "Comments"};
        tableModel = new DefaultTableModel(columns, 0);
        feedbackTable = new JTable(tableModel);
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        JComboBox<String> typeCombo = new JComboBox<>(new String[]{"COMPLIMENT", "COMPLAINT", "SUGGESTION"});
        JSpinner ratingSpinner = new JSpinner(new SpinnerNumberModel(5, 1, 5, 1));
        JTextArea commentsArea = new JTextArea(3, 20);
        commentsArea.setLineWrap(true);
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Feedback Type:"), gbc);
        gbc.gridx = 1;
        formPanel.add(typeCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Rating (1-5):"), gbc);
        gbc.gridx = 1;
        formPanel.add(ratingSpinner, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Comments:"), gbc);
        gbc.gridx = 1;
        formPanel.add(new JScrollPane(commentsArea), gbc);
        
        JButton submitButton = new JButton("Submit Feedback");
        submitButton.addActionListener(e -> {
            try {
                String type = (String) typeCombo.getSelectedItem();
                int rating = (Integer) ratingSpinner.getValue();
                String comments = commentsArea.getText().trim();
                
                Feedback feedback = feedbackService.submitFeedback(null, null, rating, type, comments);
                if (feedback != null) {
                    JOptionPane.showMessageDialog(this, "Feedback submitted!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    commentsArea.setText("");
                    refreshData();
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshData());
        
        formPanel.setBorder(BorderFactory.createTitledBorder("Customer Feedback"));
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(submitButton);
        buttonPanel.add(refreshButton);
        
        add(formPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(new JScrollPane(feedbackTable), BorderLayout.SOUTH);
        
        refreshData();
    }
    
    private void refreshData() {
        tableModel.setRowCount(0);
        List<Feedback> feedbackList = feedbackService.getAllFeedback();
        for (Feedback f : feedbackList) {
            String comments = f.getComments();
            if (comments != null && comments.length() > 50) {
                comments = comments.substring(0, 50) + "...";
            }
            tableModel.addRow(new Object[]{
                f.getFeedbackId(),
                f.getFeedbackType(),
                f.getRating(),
                f.getStatus(),
                comments
            });
        }
    }
}




