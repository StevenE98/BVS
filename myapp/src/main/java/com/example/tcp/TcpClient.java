package com.example.tcp;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

public class TcpClient {

    private Socket socket;
    private PrintWriter output;

    public TcpClient(String addressToSend, int portToSend) {
        try {
            socket = new Socket(addressToSend, portToSend);
            output = new PrintWriter(socket.getOutputStream(), true);
            System.out.println("[Client] Connected to: " + addressToSend + ":" + portToSend);
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(portToSend);
        }
    }

    public void sendMessage(String msg) {
        output.println(msg);
    }
}