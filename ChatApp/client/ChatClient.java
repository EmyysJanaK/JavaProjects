package ChatApp.client;

import java.awt.BorderLayout;
import java.io.BufferedReader;
import java.nio.Buffer;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import java.io.IOException;
import java.io.PrintWriter;

public class ChatClient {
    
    private BufferedReader in;
    private PrintWriter out;

    public ChatClient() throws IOException {
        
        JFrame frame = new JFrame("Chat Client");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setVisible(true);

        JTextArea textArea = new JTextArea(20, 50);
        textArea.setEditable(false);
        frame.add(textArea);

        JTextField input = new JTextField(40);
        JButton sendButton = new JButton("Send");

        JPanel panel = new JPanel();
        panel.add(input);
        panel.add(sendButton);
        frame.getContentPane().add(BorderLayout.CENTER, new JScrollBar());
        frame.getContentPane().add(BorderLayout.SOUTH, panel);

        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);


    }
}
