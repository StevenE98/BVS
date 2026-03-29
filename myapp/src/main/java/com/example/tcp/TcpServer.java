package com.example.tcp;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class TcpServer {

    private ServerSocket serverSocket;
    public TcpServer(int port) {
        try {
            this.serverSocket = new ServerSocket(port);
            System.out.println("Server listening to port " + port);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getMessage() throws IOException {
         while (true) {Socket socket = serverSocket.accept();  // wartet auf Verbindung
        
        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream()));
        
        String message = in.readLine();  // wartet auf Nachricht
        
        if (message != null && !message.isEmpty()) {
            socket.close();
            return message;
        }
        
        socket.close();
    }
}   
}
