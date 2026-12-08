package com.week4.studentmanagement.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Creates MySQL connections.
 * Configure credentials with environment variables:
 * DB_URL, DB_USER and DB_PASSWORD.
 */
public final class DatabaseConnection {
    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/student_management?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    private DatabaseConnection() {
        // Utility class; no instances.
    }

    public static Connection getConnection() throws SQLException {
        String url = getSetting("DB_URL", DEFAULT_URL);
        String user = getSetting("DB_USER", "root");
        String password = getSetting("DB_PASSWORD", "");

        return DriverManager.getConnection(url, user, password);
    }

    private static String getSetting(String key, String defaultValue) {
        String value = System.getenv(key);
        return (value == null || value.trim().isEmpty()) ? defaultValue : value;
    }
}
