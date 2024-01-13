package ChatApp.server;

import java.io.BufferedReader;
import java.io.PrintWriter;
import java.nio.Buffer;

public class ClientHandler implements Runnable {

    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private Set<ClientHandler> clients;
    

    
}
