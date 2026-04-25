package com.example;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class TestClient {
    public static void main(String[] args) throws Exception {
        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress address = InetAddress.getByName("localhost");
            
            String[] requests = {
                // getOperations
                "{\"jsonrpc\":\"2.0\",\"method\":\"getOperations\",\"params\":null,\"id\":1}",
                // 3 ^ 4
                "{\"jsonrpc\":\"2.0\",\"method\":\"calculate\",\"params\":{\"operation\":\"^\",\"a\":3,\"b\":4},\"id\":2}",
                // 10 + 5
                "{\"jsonrpc\":\"2.0\",\"method\":\"calculate\",\"params\":{\"operation\":\"+\",\"a\":10,\"b\":5},\"id\":3}",
                // 10 / 2
                "{\"jsonrpc\":\"2.0\",\"method\":\"calculate\",\"params\":{\"operation\":\"/\",\"a\":10,\"b\":2},\"id\":4}"
            };
            
            for (String request : requests) {
                // Senden
                byte[] buf = request.getBytes();
                DatagramPacket packet = new DatagramPacket(buf, buf.length, address, 8081);
                socket.send(packet);
                System.out.println("Gesendet:  " + request);
                
                // Antwort empfangen
                byte[] respBuf = new byte[1024];
                DatagramPacket response = new DatagramPacket(respBuf, respBuf.length);
                socket.receive(response);
                System.out.println("Antwort:   " + new String(response.getData(), 0, response.getLength()));
                System.out.println();
            }
        }
    }
}