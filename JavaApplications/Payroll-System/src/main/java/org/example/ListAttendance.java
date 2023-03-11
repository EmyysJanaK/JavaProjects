package org.example;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class ListAttendance extends JFrame implements ActionListener {

    JTable j1;
    JButton b1;
    String h[]={"Emp id","Date Time","First Half","Second Half"};
    String d[][]=new String[15][4];
    int i=0,j=0;

    public ListAttendance() {
        super("List Attendance");
        setSize(800,600);
        setLocation(400,200);

        try {
            Conn conn = new Conn();
            String query = "select * from attendance";
            ResultSet rs = conn.stmt.executeQuery(query);

            while(rs.next()) {
                d[i][j++] = rs.getString("empid");
                d[i][j++] = rs.getString("date_time");
                d[i][j++] = rs.getString("first_half");
                d[i][j++] = rs.getString("second_half");
                i++;
                j=0;
            }
        } catch (Exception e) {
            e.printStackTrace();
    }
        j1 = new JTable(d, h);
        JScrollPane jsp = new JScrollPane(j1);
        add(jsp);

        b1 = new JButton("Close");
        b1.addActionListener(this);
        add(b1, "South");

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        try{
            j1.print();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new ListAttendance().setVisible(true);
    }
}
