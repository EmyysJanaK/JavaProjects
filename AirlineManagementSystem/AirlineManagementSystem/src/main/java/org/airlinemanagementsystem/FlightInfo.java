package org.airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
//import net.proteanit.sql.DbUtils;

public class FlightInfo extends JFrame {

    public static void main(String[] args) {
        new FlightInfo();
    }

    public FlightInfo() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JTable table = new JTable();

        try {
            Conn conn = new Conn();
            ResultSet resultSet = conn.statement.executeQuery("select * from flights");
//            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
        }
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 0, 800, 500);
        add(jsp);

        setSize(800, 500);
        setLocation(400, 200);
        setVisible(true);
    }
}
