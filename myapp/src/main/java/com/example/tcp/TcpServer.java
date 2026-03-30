package com.example.tcp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class TcpServer {

    private ServerSocket serverSocket;
    private Socket socket;
    private BufferedReader in;

    public TcpServer(int port) {
        try {
            this.serverSocket = new ServerSocket(port);
            System.out.println("[Server] Listening to port " + port);
            waitForClient();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void waitForClient() throws IOException {
        System.out.println("[Server] Waiting for client...");
        socket = serverSocket.accept();
        System.out.println("[Server] Client connected from " + socket.getRemoteSocketAddress());
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
    }

    public String getMessage() throws IOException {
        // If no client connected yet, wait for one
        if (socket.isClosed()) {
            waitForClient();
        }

        String msg = in.readLine();

        // client disconnect -> msg = null
        if (msg == null) {
            System.out.println("[Server] Client disconnected");
            waitForClient();
            msg = in.readLine(); // read first message from new client
        }

        return msg;
    }
}
