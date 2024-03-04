package ChatApp.server;

import java.util.*;
import java.io.*;
import java.net.Socket;
import java.util.Set;
import java.net.ServerSocket;


public class ChatServer {

    private static Set<ClientHandler> clients = new HashSet<>();

    public static void main(String[] args) throws IOException {

        ServerSocket serverSocket = new ServerSocket(12345);
        System.out.println("Chat server started...");
        
        while(true) {
            Socket socket = serverSocket.accept();
            System.out.println("New client connected: " + socket.getInetAddress());

            ClientHandler clientHandler = new ClientHandler(socket, clients);
            clients.add(clientHandler);

            new Thread(clientHandler).start();
            // serverSocket.close();
        }
        
    }
}

    

