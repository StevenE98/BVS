package com.example;

public class ProtocolSettings{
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
    // - Windows+MacOs: host.docker.internal
    private void containerSettings() {
        this.operation = System.getenv("OPERATION");
        this.nextContainer = System.getenv("NEXT_HOST");
        this.receivePort = Integer.parseInt(System.getenv("RECEIVE_PORT"));
        this.sendPort = Integer.parseInt(System.getenv("SEND_PORT"));

        if (!this.nextContainer.equals("H")) {
            // C1/C2 container
            this.sendAddress = this.nextContainer;
        } else if (System.getProperty("os.name").contains("Linux")) {
            // Linux
            this.sendAddress = "host.docker.internal";
        } else {
            // Windows/MacOS
            this.sendAddress = "host.docker.internal";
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
