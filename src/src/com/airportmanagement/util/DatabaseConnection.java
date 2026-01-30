package com.airportmanagement.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
   
    // Try multiple connection strings in order
    private static final String[] CONNECTION_URLS = {
        // Option 1: Windows Auth with computer name
        "jdbc:sqlserver://HASSAN\\SQLEXPRESS;databaseName=airport_management;integratedSecurity=true;encrypt=true;trustServerCertificate=true;",
        // Option 2: Windows Auth with localhost
        "jdbc:sqlserver://localhost\\SQLEXPRESS;databaseName=airport_management;integratedSecurity=true;encrypt=true;trustServerCertificate=true;",
        // Option 3: Windows Auth with instance name parameter
        "jdbc:sqlserver://HASSAN;instanceName=SQLEXPRESS;databaseName=airport_management;integratedSecurity=true;encrypt=true;trustServerCertificate=true;",
        // Option 4: Windows Auth with localhost instance name
        "jdbc:sqlserver://localhost;instanceName=SQLEXPRESS;databaseName=airport_management;integratedSecurity=true;encrypt=true;trustServerCertificate=true;"
    };

    private static Connection connection = null;
    
    public static Connection getConnection() throws SQLException {
        try {
            // Check if we need to create a new connection
            boolean needNewConnection = false;
            if (connection == null) {
                needNewConnection = true;
            } else {
                try {
                    if (connection.isClosed()) {
                        needNewConnection = true;
                    }
                } catch (SQLException e) {
                    // Connection might be invalid, create new one
                    needNewConnection = true;
                }
            }
            
            if (needNewConnection) {
                Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
                
                SQLException lastException = null;
                
                // Try each connection string
                for (int i = 0; i < CONNECTION_URLS.length; i++) {
                    String url = CONNECTION_URLS[i];
                    System.out.println("Attempt " + (i + 1) + ": Trying connection string...");
                    System.out.println("URL: " + url);
                    
                    try {
                        connection = DriverManager.getConnection(url);
                        
                        if (connection != null && !connection.isClosed()) {
                            System.out.println("✓ Database connection successful!");
                            System.out.println("Working connection string: " + url);
                            return connection;
                        }
                    } catch (SQLException e) {
                        System.err.println("✗ Attempt " + (i + 1) + " failed: " + e.getMessage());
                        lastException = e;
                        connection = null; // Reset for next attempt
                    }
                }
                
                // If all attempts failed, throw the last exception with detailed message
                if (lastException != null) {
                    throw new SQLException(
                        "All connection attempts failed!\n\n" +
                        "Last error: " + lastException.getMessage() + "\n\n" +
                        "Troubleshooting steps:\n" +
                        "1. Verify SQL Server (SQLEXPRESS) service is running\n" +
                        "2. Check database 'airport_management' exists in SSMS\n" +
                        "3. Ensure Windows Authentication is enabled in SQL Server\n" +
                        "4. Verify your Windows user has access to the database\n" +
                        "5. Try enabling SQL Server Browser service\n" +
                        "6. Check if you can connect in SSMS with Windows Authentication",
                        lastException
                    );
                } else {
                    throw new SQLException("All connection attempts failed with unknown error");
                }
            }
        } catch (ClassNotFoundException e) {
            System.err.println("ERROR: SQL Server Driver not found!");
            System.err.println("Details: " + e.getMessage());
            System.err.println("Please ensure mssql-jdbc driver JAR is in the classpath");
            e.printStackTrace();
            throw new SQLException("JDBC Driver not found: " + e.getMessage(), e);
        } catch (SQLException e) {
            // Re-throw SQLException (already handled above)
            throw e;
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
            throw new SQLException("Unexpected error: " + e.getMessage(), e);
        }
        
        return connection;
    }
    
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }
}
