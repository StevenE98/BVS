package com.example.tcp;

import java.io.IOException;

import com.example.Operations;

public class Tcp {

    private final String address;
    private final String operation;
    private final String nextContainer;
    private final int receivePort;
    private final int sendPort;

    public Tcp(boolean isContainer) {
        if (isContainer) {
            // Container mode
            this.operation = System.getenv("OPERATION");
            this.nextContainer = System.getenv("NEXT_HOST");
            this.receivePort = Integer.parseInt(System.getenv("RECEIVE_PORT"));
            this.sendPort = Integer.parseInt(System.getenv("SEND_PORT"));
            this.address = !this.nextContainer.equals("H") ? this.nextContainer : "host.docker.internal";
        } else {
            // Debug mode
            this.operation = "ADD";
            this.receivePort = 9000;
            this.nextContainer = "H";
            this.sendPort = 9001;
            this.address = "localhost";
        }
    }

    public void start() {

        TcpServer server = new TcpServer(receivePort);
        TcpClient client = new TcpClient(address, sendPort);

        while (true) {
            try {
                String msg = server.getMessage().trim();
                int value = Integer.parseInt(msg);

                System.out.println("Received \"" + value + "\". Performing operation \"" + this.operation + "\"");

                int operationResult = Operations.performOperation(operation, value);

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
