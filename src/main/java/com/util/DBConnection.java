package com.student.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static Connection con;
    public static Connection getConnection() {

        try {

            if (con == null || con.isClosed()) {

                Class.forName("com.mysql.cj.jdbc.Driver");

                String url = "jdbc:mysql://localhost:3306/students";
                String username = "root";
                String password = "root";

                con = DriverManager.getConnection( url, username, password);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}