package com.airportmanagement.ui;

import com.airportmanagement.util.DatabaseConnection;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.SQLException;

public class GUIMainWindow extends JFrame {
    private JTabbedPane tabbedPane;
    
    public GUIMainWindow() {
        // Test database connection before initializing UI
        if (!testDatabaseConnection()) {
            return; // Exit if connection fails
        }
        initializeUI();
    }
    
    private boolean testDatabaseConnection() {
        try {
            Connection conn = DatabaseConnection.getConnection();
            if (conn != null && !conn.isClosed()) {
                System.out.println("Database connection verified successfully!");
                return true;
            } else {
                showConnectionError("Database connection returned null");
                return false;
            }
        } catch (SQLException e) {
            showConnectionError("Failed to connect to database:\n\n" + 
                              "Error: " + e.getMessage() + "\n\n" +
                              "Please check:\n" +
                              "1. SQL Server is running\n" +
                              "2. Database 'airport_management' exists\n" +
                              "3. Server name: HASSAN\\SQLEXPRESS\n" +
                              "4. Windows Authentication is enabled");
            e.printStackTrace();
            return false;
        } catch (Exception e) {
            showConnectionError("Unexpected error: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    private void showConnectionError(String message) {
        JOptionPane.showMessageDialog(
            null,
            message,
            "Database Connection Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
    
    private void initializeUI() {
        setTitle("Airport Management System");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Create menu bar
        createMenuBar();
        
        // Create tabbed pane
        tabbedPane = new JTabbedPane();
        tabbedPane.setTabPlacement(JTabbedPane.TOP);
        
        // Add panels for each module
        tabbedPane.addTab("Flights", new FlightPanel());
        tabbedPane.addTab("Aircraft", new AircraftPanel());
        tabbedPane.addTab("Bookings", new BookingPanel());
        tabbedPane.addTab("Passengers", new PassengerPanel());
        tabbedPane.addTab("Check-in", new CheckInPanel());
        tabbedPane.addTab("Baggage", new BaggagePanel());
        tabbedPane.addTab("Staff", new StaffPanel());
        tabbedPane.addTab("Terminals & Gates", new TerminalGatePanel());
        tabbedPane.addTab("Runway Schedule", new RunwaySchedulePanel());
        tabbedPane.addTab("Flight Status", new FlightStatusPanel());
        tabbedPane.addTab("Payments", new PaymentPanel());
        tabbedPane.addTab("Security Logs", new SecurityLogPanel());
        tabbedPane.addTab("Maintenance", new MaintenancePanel());
        tabbedPane.addTab("Feedback", new FeedbackPanel());
        tabbedPane.addTab("Reports", new ReportPanel());
        
        add(tabbedPane);
        
        // Handle window closing
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int option = JOptionPane.showConfirmDialog(
                    GUIMainWindow.this,
                    "Are you sure you want to exit?",
                    "Exit Application",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
                );
                if (option == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
    }
    
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> {
            int option = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit?",
                "Exit Application",
                JOptionPane.YES_NO_OPTION
            );
            if (option == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
        fileMenu.add(exitItem);
        
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                this,
                "Airport Management System\nVersion 1.0\n\nA comprehensive management system for airport operations.",
                "About",
                JOptionPane.INFORMATION_MESSAGE
            );
        });
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                GUIMainWindow window = new GUIMainWindow();
                window.setVisible(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                    null,
                    "Error starting application: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
                e.printStackTrace();
            }
        });
    }
}


