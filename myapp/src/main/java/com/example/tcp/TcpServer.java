package com.example.tcp;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class TcpServer {

    private ServerSocket serverSocket;
    private DataInputStream input = null;
    private int port = 8080;
    public TcpServer(int port) {
        try {
            this.port = port;
            this.serverSocket = new ServerSocket(port);
            System.out.println("Server listening to port " + port);
            
        } catch (IOException e) {
            e.getMessage();
        }
    }

    public String getMessage() throws IOException {
        while (!serverSocket.isClosed()) {
        try (Socket socket = serverSocket.accept();
             DataInputStream input = new DataInputStream(
                 new BufferedInputStream(socket.getInputStream()))) {

            System.out.println(input.readUTF());
            return input.readUTF();
            


            } catch (Exception e) {
            e.getMessage();
            }
        }      
        return null;  
    }
        
    
}
