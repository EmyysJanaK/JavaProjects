package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Salary extends JFrame implements ActionListener {

    JLabel l1,l2,l3,l4,l5,l6,l7;
    JTextField t1,t2,t3,t4,t5,t6,t7;
    JButton b1,b2; // submit and cancel buttons
    Choice c2; // dropdown for selecting employee ID

    public Salary() {
        super("Set Salary");
        setLayout(new GridLayout(8, 2, 20, 20));
        c2=new Choice();

        try{
            Conn c = new Conn();
            String query = "select * from employee";
            ResultSet resultSet = c.stmt.executeQuery(query);

            while(resultSet.next()) {
                c2.add(resultSet.getString("id"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        add(new JLabel("Select Employee ID"));
        add(c2);

        l1 = new JLabel("HRA");
        t1 = new JTextField(15);
        add(l1);
        add(t1);

        l3 = new JLabel("DA");
        t3 = new JTextField(15);
        add(l3);
        add(t3);

        l4 = new JLabel("Deductions");
        t4 = new JTextField(15);
        add(l4);
        add(t4);

        l5 = new JLabel("Other Allowances");
        t5 = new JTextField(15);
        add(l5);
        add(t5);

        l6 = new JLabel("Basic Salary");
        t6 = new JTextField(15);
        add(l6);
        add(t6);

        b1 =new JButton("Submit");
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);

        b2 = new JButton("Cancel");
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);

        add(b1);
        add(b2);

        b1.addActionListener(this);
        b2.addActionListener(this);


        setSize(450,550);
        setLocation(500,200);
        setVisible(true);


        getContentPane().setBackground(Color.WHITE);
    }

    public void actionPerformed(ActionEvent ae) {

        try{
            Conn c = new Conn();
            String hra = t1.getText();
            String id = c2.getSelectedItem();
            String da = t3.getText();
            String ded = t4.getText();
            String oa = t5.getText();
            String basic = t6.getText();

            String Query = "insert into salary values(" + id + ",'" + basic + "','" + hra + "','" + da + "','" + oa + "','" + ded + "')";
            c.stmt.executeUpdate(Query);
            JOptionPane.showMessageDialog(null,"Salary Inserted");
            this.setVisible(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Salary();

    }


}
