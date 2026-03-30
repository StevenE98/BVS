package com.example;

import java.net.InetAddress;

public class ProtocolSettings {
    private String operation;
    private String nextContainer;
    private int receivePort;
    private int sendPort;
    private String sendAddress;

    ProtocolSettings(boolean isContainer) {
        if (isContainer) {
            containerSettings();
        } else {
            debugSettings();
        }
    }

    // Containers can talk with each other using <containerName>:<port>.
    // C3, however, needs to talk the host directly, which depends on the OS used.
    // - Linux: 172.17.0.1 (default bridge)
    // - Windows+MacOS: host.docker.internal
    // Note: First we check Windows+MacOS and then Linux, as containers internally
    // use Linux, which causes the ping used to check the default bridge to work.
    private void containerSettings() {
        this.operation = System.getenv("OPERATION");
        this.nextContainer = System.getenv("NEXT_HOST");
        this.receivePort = Integer.parseInt(System.getenv("RECEIVE_PORT"));
        this.sendPort = Integer.parseInt(System.getenv("SEND_PORT"));

        String dockerWindowsBridgeAddress = "host.docker.internal";
        String dockerLinuxBridgeAddress = "172.17.0.1";

        // Setting for C1/C2 container
        if (!this.nextContainer.equals("H")) {
            
            this.sendAddress = this.nextContainer;
            return;

        }

        // Setting for C3 container, Windows/MacOS check
        try {
            if (InetAddress.getByName(dockerWindowsBridgeAddress).isReachable(5000)) {

                this.sendAddress = dockerWindowsBridgeAddress;
                return;
            }
        } catch (Exception e) {
            // e.printStackTrace();
        }
        
        // Setting for C3 container, Linux check
        this.sendAddress = dockerLinuxBridgeAddress;
        try {
            if (InetAddress.getByName(dockerLinuxBridgeAddress).isReachable(5000)) {

                this.sendAddress = dockerLinuxBridgeAddress;
                return;
            }
        } catch (Exception e) {
            // e.printStackTrace();
        }
    }

    private void debugSettings() {
        this.operation = "ADD";
        this.receivePort = 9000;
        this.nextContainer = "H";
        this.sendPort = 9001;
        this.sendAddress = "localhost";
    }

    public String getOperation() {
        return operation;
    }

    public String getNextContainer() {
        return nextContainer;
    }

    public int getReceivePort() {
        return receivePort;
    }

    public int getSendPort() {
        return sendPort;
    }

    public String getSendAddress() {
        return sendAddress;
    }

}
