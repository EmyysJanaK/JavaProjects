package org.example;

import java.sql.Connection;
import java.sql.Statement;

public class Conn {

    public Connection con;
    public Statement stmt;

    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = java.sql.DriverManager.getConnection("jdbc:mysql://localhost:3306/payroll", "root", "123456");
            stmt = con.createStatement();
        } catch (Exception e) {
            System.out.println("Driver not found");
            e.printStackTrace();
        }
    }

    // test method to check connection
    public void testConnection() {
        try {
            if (con != null && !con.isClosed()) {
                System.out.println("Connection established successfully.");
            } else {
                System.out.println("Failed to establish connection.");
            }
        } catch (Exception e) {
            System.out.println("Error checking connection: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Conn conn = new Conn();
        conn.testConnection();
    }

}
