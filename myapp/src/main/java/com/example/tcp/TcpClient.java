package com.example.tcp;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

public class TcpClient {

    
    private final String address;
    private final int port;

    public TcpClient(String addressToSend, int portToSend) {
        this.address = addressToSend;
        this.port = portToSend;
        
    }

    public void sendMessage(String msg) {
        int retries = 60; 
        while (retries > 0) {
        try (Socket socket = new Socket(address, port);
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true)) {
            System.out.println("connected to: " + address + ":" + port);
            output.println(msg); 
            return;

        } catch (IOException e) {
            System.err.println("Connection failed, retrying... (" + retries + ")");
            retries--;
            try { Thread.sleep(1000); } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
            }
        }
    }

}
}