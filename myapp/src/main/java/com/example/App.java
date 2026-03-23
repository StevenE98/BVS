package com.example;

import java.io.IOException;

import com.example.udp.UdpClient;
import com.example.udp.UdpServer;

public class App {

    public static void main(String[] args) throws IOException {
        UdpClient client = new UdpClient("localhost");
        UdpServer server = new UdpServer();

        while (true) {
            String msg = server.getMessage();
            System.out.println("Message received: "+ msg);
            // performOperation(5);
            client.sendMessage(msg);
        }
    }

    private int performOperation(int msgValue) {

        switch (System.getenv("OPERATION")) {
            case "ADD":
                return Operations.addition(msgValue);
            case "SUBTRACT":
                return Operations.subtraction(msgValue);
            case "DOUBLE":
                return Operations.leftShift(msgValue);
            case "HALF":
                return Operations.rightShift(msgValue);
            default:
                throw new IllegalArgumentException();
        }
    }

}
