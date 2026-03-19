package com.interra.baton.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.net.Socket;

public class DBConnector {

    private static Connection conn = null;

    // ==============================
    // Get or Reconnect Connection
    // ==============================
    public static synchronized Connection getConnection() {
        try {
            if (conn != null && !conn.isClosed() && conn.isValid(2)) {
                return conn; // reuse if still alive
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return createConnection(); // reconnect
    }

    // ==============================
    // Create New Connection with Retry
    // ==============================
    private static Connection createConnection() {
        String host = "192.168.4.98";
        int port = 5432;
        String url = "jdbc:postgresql://" + host + ":" + port + "/Pareeksha";
        String user = "postgres";
        String password = "xp2kal1";

        int attempts = 0;
        int maxAttempts = 12; // retry for ~1 min (12 * 5 sec)

        while (conn == null && attempts < maxAttempts) {
            attempts++;
            try (Socket socket = new Socket(host, port)) {
                conn = DriverManager.getConnection(url, user, password);
                System.out.println("Connected to PostgreSQL successfully!");
            } catch (Exception e) {
                System.err.println("PostgreSQL not available (attempt " + attempts + "). Retrying in 5 sec...");
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        if (conn == null) {
            throw new RuntimeException("Could not connect to PostgreSQL after " + maxAttempts + " attempts.");
        }

        return conn;
    }

    // ==============================
    // Execute Update (Insert/Update/Delete)
    // ==============================
    public static int executeUpdate(String query) {
        int rows = 0;
        for (int i = 0; i < 2; i++) { // try twice max
            try (Statement stmt = getConnection().createStatement()) {
                rows = stmt.executeUpdate(query);
                break; // success
            } catch (SQLException e) {
                e.printStackTrace();
                conn = null; // force reconnect next time
            }
        }
        return rows;
    }

    // ==============================
    // Fetch Single Value
    // ==============================
    public static String fetchFirstValueFromQuery(String query) {
        String value = null;
        for (int i = 0; i < 2; i++) {
            try (Statement stmt = getConnection().createStatement();
                 ResultSet rs = stmt.executeQuery(query)) {
                if (rs.next()) {
                    value = rs.getString(1);
                }
                break;
            } catch (SQLException e) {
                e.printStackTrace();
                conn = null; // reconnect
            }
        }
        return value;
    }

    // ==============================
    // Execute Query (Caller must close ResultSet & Statement)
    // ==============================
    public static ResultSet executeQ(String query) throws SQLException {
        Statement stmt = getConnection().createStatement(
                ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_READ_ONLY);
        return stmt.executeQuery(query); 
        // ⚠ Caller must close both stmt and rs later
    }

    // ==============================
    // Disconnect DB
    // ==============================
    public static void disconnectDB() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                TLM.accessTLM().addReport("The connection to db is now closed", 1);
            } else {
                TLM.accessTLM().addReport("The connection to db is already closed", 1);
            }
        } catch (SQLException e) {
            TLM.accessTLM().addReport("Exception in closing connection to the db", 1);
            e.printStackTrace();
        }
    }
}
