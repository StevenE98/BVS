package com.example.udp;

import java.io.IOException;
import com.example.Operations;

public class Udp {
    private final String address;
    private final String operation;
    private final String currentContainer;
    private final String nextContainer;
    private final int receivePort;
    private final int sendPort;

    public Udp() {
        this.operation = System.getenv("OPERATION");
        this.currentContainer = System.getenv("CURRENT_CONTAINER");
        this.nextContainer = System.getenv("NEXT_HOST");
        this.receivePort = Integer.parseInt(System.getenv("RECEIVE_PORT"));
        this.sendPort = Integer.parseInt(System.getenv("SEND_PORT"));
        this.address = !this.nextContainer.equals("H") ? this.nextContainer : "172.17.0.1";
    }

    public void start() {
        UdpServer server = new UdpServer(receivePort);
        UdpClient client = new UdpClient(address, sendPort);

        while (true) {
            try {
                String msg = server.getMessage().trim();
                int value = Integer.parseInt(msg);

                System.out.println("[" + this.currentContainer +"] Received \"" + value + "\". Performing operation \"" + this.operation + "\"");

                int operationResult = performOperation(operation, value);

                System.out.println("[" + this.currentContainer +"] Sending \"" + operationResult + "\" to " + this.nextContainer );

                client.sendMessage(String.valueOf(operationResult));
                
            } catch (IOException e) {
                e.printStackTrace();
            } catch (NumberFormatException e) {
                System.out.println("Given value is not an integer. Try again");
            }
        }
    }

    private int performOperation(String operation, int msgValue) {

        switch (operation) {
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







