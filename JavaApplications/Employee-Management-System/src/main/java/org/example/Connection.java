package org.example;

import java.sql.DriverManager;
import java.sql.Statement;

public class Connection {
    public Connection connection;
    public Statement stmt;

    public Connection () {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
//            connection = java.sql.DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_db", "root", "123456");
////            stmt = connection.createStatement();
        } catch(
                Exception e)

        {
            e.printStackTrace();
        }
    }

    // test method to check connection
//    public void testConnection() {
//        try {
//            if (connection != null && !connection.isClosed()) {
//                System.out.println("Connection established successfully.");
//            } else {
//                System.out.println("Failed to establish connection.");
//            }
//        } catch (Exception e) {
//            System.out.println("Error checking connection: " + e.getMessage());
//        }
//    }

    public static void main(String[] args) {
        Connection conn = new Connection();
        //conn.testConnection();
    }

}
