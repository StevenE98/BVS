package com.example.udp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class UdpServer {

    private DatagramSocket socket;
    private byte[] buf = new byte[256];
    private int port = 8080;

    public UdpServer(int port) {
        try {
            socket = new DatagramSocket(port);
        } catch (SocketException e) {
            e.printStackTrace();
        }
    }

    public String getMessage() throws IOException {
        DatagramPacket packet = new DatagramPacket(buf, buf.length);
   
        System.out.println("\nWaiting for message on localhost:" + port + "...");
        socket.receive(packet); // waits until a message is received

        return new String(packet.getData(), 0, packet.getLength());
    }

}
