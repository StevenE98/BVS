package com.example.tcp;

import java.io.IOException;

import com.example.Operations;
import com.example.ProtocolSettings;

public class Tcp {

    private final String operation;
    private final String nextContainer;
    private final int receivePort;
    private final String sendAddress;
    private final int sendPort;

    public Tcp(ProtocolSettings settings) {
        this.operation = settings.getOperation();
        this.nextContainer = settings.getNextContainer();
        this.receivePort = settings.getReceivePort();
        this.sendAddress = settings.getSendAddress();
        this.sendPort = settings.getSendPort();
    }

    public void start() {
        TcpClient client = new TcpClient(this.sendAddress, this.sendPort);
        TcpServer server = new TcpServer(this.receivePort);

        while (true) {
            try {
                String msg = server.getMessage();

                // Just in case a client connects and disconnects
                if (msg == null) {
                    continue;
                }

                int value = Integer.parseInt(msg.trim());

                System.out.println("Received \"" + value + "\". Performing operation \"" + this.operation + "\"");

                int operationResult = Operations.performOperation(this.operation, value);

                System.out.println("Sending \"" + operationResult + "\" to " + this.nextContainer);

                client.sendMessage(String.valueOf(operationResult));

            } catch (IOException e) {
                e.printStackTrace();
            } catch (NumberFormatException e) {
                System.out.println("Given value is not an integer. Try again");
            } 
        }
    }
}
