package com.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    
    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/studentdb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root";  // Change to your MySQL password
    
    public static Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName(DB_DRIVER);
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("✓ Database connection successful!");
        } catch (ClassNotFoundException e) {
            System.out.println("✗ JDBC Driver not found!");
            System.out.println("✗ Make sure mysql-connector-java-8.0.x.jar is in WebContent/WEB-INF/lib/");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("✗ Connection failed!");
            System.out.println("✗ Check: Database URL, Username, Password");
            e.printStackTrace();
        }
        return connection;
    }
    
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}