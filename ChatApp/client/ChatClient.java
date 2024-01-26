package ChatApp.client;

import java.awt.BorderLayout;
import java.io.BufferedReader;


import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

// public class ChatClient {
    
//     private BufferedReader in;
//     private PrintWriter out;

//     public ChatClient() throws IOException {
        
//         JFrame frame = new JFrame("Chat Client");
//         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         frame.setSize(400, 300);
//         frame.setVisible(true);

//         JTextArea textArea = new JTextArea(20, 50);
//         textArea.setEditable(false);
//         frame.add(textArea);

//         JTextField input = new JTextField(40);
//         JButton sendButton = new JButton("Send");

//         JPanel panel = new JPanel();
//         panel.add(input);
//         panel.add(sendButton);
//         frame.getContentPane().add(BorderLayout.CENTER, new JScrollBar());
//         frame.getContentPane().add(BorderLayout.SOUTH, panel);

//         frame.pack();
//         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         frame.setVisible(true);

//         try {
//             Socket socket = new Socket("localhost", 12345);
//             in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
//             out = new PrintWriter(socket.getOutputStream(), true);

//             // Sending message
//             sendButton.addActionListener(e -> {
//                 out.println(input.getText());
//                 textArea.append("Me: " + input.getText() + "\n");
//                 input.setText("");
//             });

//             // Receiving messages
//             new Thread(() -> {
//                 String line;
//                 try {
//                     while ((line = in.readLine()) != null) {
//                         textArea.append("Friend: " + line + "\n");
//                     }
//                 } catch (IOException ex) {
//                     textArea.append("Disconnected from server.\n");
//                 }
//             }).start();

//             // socket.close();

//         } catch (IOException e) {
//             textArea.setText("Unable to connect to server.\n");
//         }
//     }

//     // public void close() {
//     //     try {
//     //         if (in != null) in.close();
//     //         if (out != null) out.close();
//     //     } catch (IOException e) {
//     //         e.printStackTrace();
//     //     }
//     // }

//     public static void main(String[] args) {
//         SwingUtilities.invokeLater(() -> {
//             try {
//                 new ChatClient();
//             } catch (IOException e) {
//                 e.printStackTrace();
//             }
//         });
//     }

    
// }

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;



public class ChatClient {
    private BufferedReader in;
    private PrintWriter out;

    public ChatClient() {
        JFrame frame = new JFrame("Chat Client");
        JTextArea area = new JTextArea(20, 50);
        area.setEditable(false);
        JTextField input = new JTextField(40);
        JButton sendButton = new JButton("Send");

        JPanel panel = new JPanel();
        panel.add(input);
        panel.add(sendButton);
        frame.getContentPane().add(BorderLayout.CENTER, new JScrollPane(area));
        frame.getContentPane().add(BorderLayout.SOUTH, panel);

        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        try {
            Socket socket = new Socket("localhost", 12345);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            // Sending message
            sendButton.addActionListener(e -> {
                out.println(input.getText());
                area.append("Me: " + input.getText() + "\n");
                input.setText("");
            });

            // Receiving messages
            new Thread(() -> {
                String line;
                try {
                    while ((line = in.readLine()) != null) {
                        area.append("Friend: " + line + "\n");
                    }
                } catch (IOException ex) {
                    area.append("Disconnected from server.\n");
                }
            }).start();

        } catch (IOException e) {
            area.setText("Unable to connect to server.\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ChatClient::new);
    }
}
