package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;

        try {
            // Database URL
            String url = "jdbc:mysql://localhost:3306/garage_db";

            // Username & Password
            String user = "root";
            String password = "1234"; // change if your password is different

            // Establish connection
            con = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {
            System.out.println("Connection Error: " + e.getMessage());
        }

        return con;
    }
}