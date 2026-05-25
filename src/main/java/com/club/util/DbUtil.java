package com.club.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DbUtil {

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError("MySQL JDBC driver introuvable: " + e.getMessage());
        }
    }

    private DbUtil() {
        // Constructeur privé pour empêcher l'instanciation
    }

    public static Connection getConnection() throws SQLException {
        // Configuration pour ton conteneur Docker club-mysql, mettre localhost:3307
        String url = firstNonBlank(System.getenv("JDBC_URL"),
                "jdbc:mysql://localhost:3307/clubsport_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
        String user = firstNonBlank(System.getenv("JDBC_USER"), "clubuser");

        String password = firstNonBlank(System.getenv("JDBC_PASSWORD"), "clubpass");

        return DriverManager.getConnection(url, user, password);
    }

    // Cette méthode doit impérativement être APRES getConnection() mais AVANT la
    // dernière accolade }
    private static String firstNonBlank(String value, String defaultValue) {
        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }
        return value.trim();
    }
}