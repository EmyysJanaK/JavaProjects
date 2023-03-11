package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class PaySlip extends JFrame implements ActionListener {

    Choice c1;
    JTextArea t1;
    JButton b1;

    PaySlip() {
        setSize(800,700);
        setLocation(600,200);
        c1 = new Choice();

        try{
            Conn conn= new Conn();
            String query = "select * from salary";
            ResultSet resultSet = conn.stmt.executeQuery(query);

            while(resultSet.next()) {
                c1.add(resultSet.getString("id"));
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        setLayout(new BorderLayout());

        JPanel p1 = new JPanel();
        p1.add(new JLabel("Select Id"));
        p1.add(c1);
        add(p1,"North");
        // c1.addItemListener(this);

        t1 = new JTextArea(30,80);
        JScrollPane jsp = new JScrollPane(t1);

        Font f1 = new Font("arial",Font.BOLD,20);
        t1.setFont(f1);

        b1 = new JButton("Generate Pay Slip");

        add(b1,"South");
        add(jsp,"Center");
        b1.addActionListener(this);
    }

    public void actionPerformed(ActionEvent ae) {

        try {
            Conn conn =  new Conn();

            ResultSet resultSet = conn.stmt.executeQuery("select * from employee where id=" + c1.getSelectedItem());
            resultSet.next();
            String name = resultSet.getString("name");
            resultSet.close();

            resultSet = conn.stmt.executeQuery("select * from salary where id=" + c1.getSelectedItem());
            double gross = 0;
            double net = 0;

            Date d1 = new java.util.Date();
            int month = d1.getMonth();
            t1.setText(" ----------------   PAY SLIP FOR THE MONTH OF "+month+" ,2019  ------------------------");
            t1.append("\n");

            if(resultSet.next()){

                t1.append("\n     Employee ID "+resultSet.getString("id"));
                t1.append("\n     Employee Name "+name);

                t1.append("\n----------------------------------------------------------------");
                t1.append("\n");

                double hra = resultSet.getDouble("hra");
                t1.append("\n                  HRA         : "+hra);
                double da  = resultSet.getDouble("da");
                t1.append("\n                  DA          : "+da);
                double med  = resultSet.getDouble("med");
                t1.append("\n                  MED         : "+med);
                double pf  = resultSet.getDouble("pf");
                t1.append("\n                  PF          : "+pf);
                double basic = resultSet.getDouble("basic_salary");
                gross = hra+da+med+pf+basic;
                net = gross - pf;
                t1.append("\n                  BASIC SALARY : "+basic);

                t1.append("\n-------------------------------------------------------");
                t1.append("\n");

                t1.append("\n       GROSS SALARY :"+gross+"    \n       NET SALARY : "+net);
                t1.append("\n       Tax   :   2.1% of gross "+ (gross*2.1/100));
                t1.append("\n -------------------------------------------------");
                t1.append("\n");
                t1.append("\n");
                t1.append("\n");
                t1.append("   (  Signature  )      ");

            }
        }catch(Exception ee) {
            ee.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new PaySlip().setVisible(true);
    }
}
