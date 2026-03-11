package com.example.assign1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DatabaseHelper {

    //Database connection
    private static final String URL      = "jdbc:mysql://localhost:3306/deesfood";
    private static final String USER     = "root";
    private static final String PASSWORD = "123456";

    //connection to the database
    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // REGISTER a new user & Returns true if successful, false if username already exists
    public static boolean registerUser(String name, String username, String password) {
        String sql = "INSERT INTO users (name, username, password) VALUES (?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setString(2, username);
            stmt.setString(3, password);
            stmt.executeUpdate();
            return true;

        } catch (Exception e) {
            // If username already exists MySQL throws a duplicate key error
            System.out.println("Register error: " + e.getMessage());
            return false;
        }
    }

    // LOGIN — check if username,password exist in the database Returns the user's full name if found, null if not found
    public static String loginUser(String username, String password) {
        String sql = "SELECT name FROM users WHERE username = ? AND password = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getString("name"); // login successful, return name
            }

        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
        }

        return null;
    }

    public static boolean usernameExists(String username) {
        String sql = "SELECT id FROM users WHERE username = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            return rs.next(); // true if a row was found

        } catch (Exception e) {
            System.out.println("Check username error: " + e.getMessage());
        }

        return false;
    }

    // SAVE a transaction to the database
    public static boolean saveTransaction(String username, String food, String dessert,
                                          String drink, double total,
                                          double cashPaid, double change,
                                          String dateTime) {

        String sql = "INSERT INTO transactions " +
                "(username, food, dessert, drink, total, cash_paid, change_amt, date_time) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, food);
            stmt.setString(3, dessert);
            stmt.setString(4, drink);
            stmt.setDouble(5, total);
            stmt.setDouble(6, cashPaid);
            stmt.setDouble(7, change);
            stmt.setString(8, dateTime);

            stmt.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Save transaction error: " + e.getMessage());
            return false;
        }
    }
}