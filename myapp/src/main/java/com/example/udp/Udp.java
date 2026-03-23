package com.example.udp;

import java.io.IOException;

import com.example.Operations;

public class Udp {
    private String address;
    private String operation;
    private String currentContainer;
    private String nextContainter;
    private int receivePort;
    private int sendPort;

    public Udp() {
        this.address = "localhost";
        this.operation = System.getenv("OPERATION") == null ? "HALF" : System.getenv("OPERATION");
        this.currentContainer = System.getenv("CURRENT_CONTAINER") == null ? "C1" : System.getenv("CURRENT_CONTAINER");
        this.nextContainter = System.getenv("NEXT_HOST") == null ? "C2" : System.getenv("NEXT_HOST");
        this.receivePort = System.getenv("RECEIVE_PORT") == null ? 8080 : Integer.parseInt(System.getenv("RECEIVE_PORT"));
        this.sendPort = System.getenv("SEND_PORT") == null ? 4445 : Integer.parseInt(System.getenv("RECEIVE_PORT"));
    }

    public void start() {
        UdpServer server = new UdpServer(receivePort);
        UdpClient client = new UdpClient(address, sendPort, nextContainter);

        while (true) {
            try {
                String msg = server.getMessage();

                // [0] -> Number
                // [1] -> Container where this messsage is being sent to
                String[] splitMsg = msg.split(",");

                if (!splitMsg[1].replace("\n", "").equals(currentContainer)) {
                    continue;
                }

                int operationResult = performOperation(operation, Integer.parseInt(splitMsg[0]));

                String sendMsg = operationResult + "," + nextContainter;
                client.sendMessage(sendMsg);
            } catch (IOException e) {
                e.printStackTrace();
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
