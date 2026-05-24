package com.hospital.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/hospital_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USERNAME = resolveUsername();
    private static final String PASSWORD = resolvePassword();

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException exception) {
            throw new SQLException("MySQL JDBC driver not found", exception);
        }
        if (USERNAME == null || USERNAME.trim().isEmpty()) {
            throw new SQLException("MySQL username is not configured. Set the HOSPITAL_DB_USERNAME environment variable or the hospital.db.username system property.");
        }
        if (PASSWORD == null || PASSWORD.trim().isEmpty() || "YOUR_MYSQL_PASSWORD".equals(PASSWORD)) {
            throw new SQLException("MySQL password is not configured. Set the HOSPITAL_DB_PASSWORD environment variable or the hospital.db.password system property.");
        }
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    private static String resolveUsername() {
        String systemProperty = System.getProperty("hospital.db.username");
        if (systemProperty != null && !systemProperty.trim().isEmpty()) {
            return systemProperty.trim();
        }

        String environmentVariable = System.getenv("HOSPITAL_DB_USERNAME");
        if (environmentVariable != null && !environmentVariable.trim().isEmpty()) {
            return environmentVariable.trim();
        }

        return "hospital_app";
    }

    private static String resolvePassword() {
        String systemProperty = System.getProperty("hospital.db.password");
        if (systemProperty != null && !systemProperty.trim().isEmpty()) {
            return systemProperty.trim();
        }

        String environmentVariable = System.getenv("HOSPITAL_DB_PASSWORD");
        if (environmentVariable != null && !environmentVariable.trim().isEmpty()) {
            return environmentVariable.trim();
        }

        return "YOUR_MYSQL_PASSWORD";
    }
}
