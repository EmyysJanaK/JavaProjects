package ChatApp.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.Buffer;
import java.net.Socket;
import java.util.Set;
import java.util.HashSet;
import java.io.InputStreamReader;
import java.io.IOException;
import java.net.ServerSocket;


public class ClientHandler implements Runnable {

    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private Set<ClientHandler> clients;

    public ClientHandler(Socket socket, Set<ClientHandler> clients) throws IOException {
        this.socket = socket;
        this.clients = clients;
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream(), true);
    }
    
    public void run() {
        String message;
        try {
            while((message = in.readLine()) != null) {
                System.out.println("Received: " + message);
                for(ClientHandler client : clients) {
                    if(client != this) {
                        client.out.println(message);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error in client handler: " + e.getMessage());
        } finally {
            try {
                clients.remove(this);
                socket.close();
            } catch (IOException e) {
                System.out.println("Error closing socket: " + e.getMessage());
            }
        }
    }

    
}
