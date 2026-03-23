package com.example.udp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UdpClient {

    private DatagramSocket socket;
    private InetAddress address;
    private byte[] buf;
    private int port;

    public UdpClient(String addressToSend, int portToSend, String nextContainerName) {
        try {
            this.socket = new DatagramSocket();
            this.address = InetAddress.getByName(addressToSend);
            this.port = portToSend;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sendMessage(String msg) throws IOException {
        System.out.println(msg);
        this.buf = msg.getBytes();
        DatagramPacket packet = new DatagramPacket(this.buf, this.buf.length, this.address, this.port);
        socket.send(packet);
    }
}
