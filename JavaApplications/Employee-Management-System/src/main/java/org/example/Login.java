package org.example;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JLabel messageLabel;

    public Login() {
        // Set up the frame
        setTitle("Login");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Create UI components
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(50, 30, 80, 25);
        add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(150, 30, 100, 25);
        add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 70, 80, 25);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 70, 100, 25);
        add(passwordField);

        loginButton = new JButton("Login");
        loginButton.setBounds(100, 110, 80, 25);
        loginButton.addActionListener(this);
        add(loginButton);

        messageLabel = new JLabel("");
        messageLabel.setBounds(50, 140, 200, 25);
        add(messageLabel);

        // Set frame visibility
        setVisible(true);
    }


    public void actionPerformed(java.awt.event.ActionEvent ae) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String query = "SELECT * FROM users WHERE username = '" + username + "' AND password = '" + password + "'";

        try {
            Connection connection =  new Connection();
            ResultSet rs = connection.stmt.executeQuery(query);
            if (rs.next()) {
                setVisible(false);
            } else {
                messageLabel.setText("Invalid username or password.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new Login();
    }
}
