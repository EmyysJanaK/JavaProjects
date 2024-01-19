package ChatApp.client;

import java.io.BufferedReader;
import java.nio.Buffer;

import javax.swing.JFrame;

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
    }
}
