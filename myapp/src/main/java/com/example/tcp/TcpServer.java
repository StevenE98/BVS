package com.example.tcp;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class TcpServer {

    private ServerSocket serverSocket;
    private Socket socket;
    private DataInputStream input = null;
    private int port = 8080;
    public TcpServer(int port) {
        try {
            this.port = port;
            this.serverSocket = new ServerSocket(port);
            this.socket = this.serverSocket.accept();
            input = new DataInputStream(
                new BufferedInputStream(socket.getInputStream())
            );
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getMessage() throws IOException {
        System.out.println("Waiting for message on localhost:" + this.port + "...");
        return this.input.readUTF();
        
    }
}
