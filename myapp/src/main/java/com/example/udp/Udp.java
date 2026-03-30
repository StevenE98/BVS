package com.example.udp;

import java.io.IOException;

import com.example.Operations;
import com.example.ProtocolSettings;

public class Udp {
    private final String operation;
    private final String nextContainer;
    private final int receivePort;
    private final String sendAddress;
    private final int sendPort;

    public Udp(ProtocolSettings settings) {
        this.operation = settings.getOperation();
        this.nextContainer = settings.getNextContainer();
        this.receivePort = settings.getReceivePort();
        this.sendAddress = settings.getSendAddress();
        this.sendPort = settings.getSendPort();
    }

    public void start() {
        
        UdpServer server = new UdpServer(this.receivePort);
        UdpClient client = new UdpClient(this.sendAddress, this.sendPort);

        while (true) {
            try {
                String msg = server.getMessage().trim();
                int value = Integer.parseInt(msg);

                System.out.println("Received \"" + value + "\". Performing operation \"" + this.operation + "\"");

                int operationResult = Operations.performOperation(this.operation, value);

                System.out.println("Sending \"" + operationResult + "\" to " + this.nextContainer);

                client.sendMessage(String.valueOf(operationResult) + "\n");

            } catch (IOException e) {
                e.printStackTrace();
            } catch (NumberFormatException e) {
                System.out.println("Given value is not an integer. Try again");
            }
        }
    }
}
