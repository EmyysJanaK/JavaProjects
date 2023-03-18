package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RemoveEmployee extends JFrame implements ActionListener {

    Choice cemployee;
    JButton delete, back;

    public RemoveEmployee() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("Remove Employee");
        heading.setBounds(320, 30, 500, 50);
        heading.setFont(new Font("SAN_SERIF", Font.BOLD, 25));
        add(heading);

        JLabel labelempId = new JLabel("Select Employee ID");
        labelempId.setBounds(50, 150, 150, 30);
        labelempId.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelempId);

        cemployee = new Choice();
        cemployee.setBounds(200, 150, 150, 30);
        add(cemployee);

        // Populate Choice with employee IDs (this should be fetched from the database)
        // Example: cemployee.add("EMP001");

        delete = new JButton("Delete");
        delete.setBounds(400, 150, 100, 30);
        delete.addActionListener(this);
        add(delete);

        back = new JButton("Back");
        back.setBounds(550, 150, 100, 30);
        back.addActionListener(this);
        add(back);

        setSize(800, 400);
        setLocationRelativeTo(null);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == delete) {
            try {
                Connection c = new Connection();
                String query = "delete from employee where empId = '"+cemployee.getSelectedItem()+"'";
                c.stmt.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Employee Information Deleted Sucessfully");
                setVisible(false);
                new Home();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
            new Home();
        }
    }
}
