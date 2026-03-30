package com.example.udp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

import com.example.App;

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

        try {
                System.out.println("Windows IP:" + InetAddress.getByName("host.docker.internal").isReachable(5000));
            } catch (IOException ex) {
                System.getLogger(App.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
   
        System.out.println("Waiting for message on localhost:" + port + "...");
        socket.receive(packet); // waits until a message is received

        return new String(packet.getData(), 0, packet.getLength());
    }

}
