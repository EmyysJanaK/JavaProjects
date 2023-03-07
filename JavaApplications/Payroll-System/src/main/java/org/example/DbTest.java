package org.example;

import java.sql.*;

public class DbTest {
    public static void main(String[] args) {
        System.out.println("Database Test Application");
        String dbUrl = "jdbc:mysql://localhost:3306/payroll";
        String username = "root";
        String password = "123456";
        try {
            Connection conn = DriverManager.getConnection(dbUrl, username, password);
            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery("select * from employee");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                String phone = rs.getString("phone");
                String address = rs.getString("address");
                String department = rs.getString("department");
                String designation = rs.getString("designation");
                String city = rs.getString("city");
                String state = rs.getString("state");

                System.out.println("ID: " + id + ", Name: " + name + ", Email: " + email +
                        ", Phone: " + phone + ", Address: " + address + ", Department: " + department +
                        ", Designation: " + designation + ", City: " + city + ", State: " + state);

            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }



    }
}
