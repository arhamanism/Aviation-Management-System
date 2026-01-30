package com.airportmanagement.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.IOException;

public class ConnectionPool {
    private static Connection connection = null;
    private static boolean connectionClosed = false;

    public static Connection getConnection() throws SQLException {
        // If connection exists and is not closed, return it
        if (connection != null && !connection.isClosed()) {
            return connection;
        }

        // Create new connection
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
                // Driver not found
            }
            connection = DriverManager.getConnection(url, user, pass);
        } else {
            String url = props.getProperty("db.url",
                    "jdbc:sqlserver://localhost;databaseName=airport_management;integratedSecurity=true;encrypt=true;trustServerCertificate=true;");
            connection = DriverManager.getConnection(url);
        }

        connectionClosed = false;
        return connection;
    }

    public static void closeConnection() {
        if (connection != null && !connectionClosed) {
            try {
                connection.close();
                connectionClosed = true;
            } catch (SQLException e) {
                // ignore
            }
        }
    }

    public static boolean isConnectionClosed() {
        try {
            return connection == null || connection.isClosed();
        } catch (SQLException e) {
            return true;
        }
    }
}
