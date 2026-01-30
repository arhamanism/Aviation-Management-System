package com.airportmanagement.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.IOException;

public class DatabaseConnection {
    private static Connection connection = null;
    private static final Object lock = new Object();

    public static Connection getConnection() throws SQLException {
        synchronized (lock) {
            // If connection exists and is not closed, return it
            if (connection != null) {
                try {
                    if (!connection.isClosed()) {
                        return connection;
                    }
                } catch (SQLException e) {
                    connection = null;
                }
            }

            Properties props = new Properties();
            try (InputStream in = new FileInputStream("db.properties")) {
                props.load(in);
            } catch (IOException e) {
                // No properties file - will use defaults
            }

            String dbType = props.getProperty("db.type", "mysql");

            if ("mysql".equalsIgnoreCase(dbType)) {
                String url = props.getProperty("db.url",
                        "jdbc:mysql://localhost:3306/airpot_management?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
                String user = props.getProperty("db.user", "root");
                String pass = props.getProperty("db.password", "");
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                } catch (ClassNotFoundException e) {
                    // Driver not found; the launcher must ensure the connector jar is present
                }
                connection = DriverManager.getConnection(url, user, pass);
            } else {
                // Fallback to SQL Server if specified
                String url = props.getProperty("db.url",
                        "jdbc:sqlserver://localhost;databaseName=airport_management;integratedSecurity=true;encrypt=true;trustServerCertificate=true;");
                connection = DriverManager.getConnection(url);
            }

            return connection;
        }
    }

    public static void closeConnection() {
        synchronized (lock) {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    // ignore
                }
                connection = null;
            }
        }
    }
}
