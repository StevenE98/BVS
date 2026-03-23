package com.example.udp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UdpClient {

    private DatagramSocket socket;
    private InetAddress address;
    private byte[] buf;

    public UdpClient(String addressToSend) {
        try {
            socket = new DatagramSocket();
            address = InetAddress.getByName(addressToSend);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sendMessage(String msg) throws IOException {
        buf = msg.getBytes();
        DatagramPacket packet = new DatagramPacket(buf, buf.length, address, 4445);
        socket.send(packet);
    }
}
