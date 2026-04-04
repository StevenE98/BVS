package com.example;

import java.net.InetAddress;

public class ProtocolSettings {
    private String operation;
    private String nextContainer;
    private int receivePort;
    private int sendPort;
    private String sendAddress;

    private String dockerWindowsBridgeAddress = "host.docker.internal";
    private String dockerLinuxBridgeAddress = "172.17.0.1";

    ProtocolSettings(boolean isContainer, String operation) {
        if (isContainer) {
            containerSettings();
        } else {
            debugSettings(operation);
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

        // Setting for C1/C2 container
        if (!this.nextContainer.equals("H")) {
            this.sendAddress = this.nextContainer;
            return;
        }

        // Setting for C3 container, Windows/MacOS check
        determineHostOs();
    }

    private void determineHostOs() {

        String envVarHostOs = System.getenv("HOST_OS");

        // Try 1: check OS through environmental variables (containers)
        if (envVarHostOs != null && !envVarHostOs.isEmpty()) {
            switch (envVarHostOs) {
                case "linux":
                    this.sendAddress = dockerLinuxBridgeAddress;
                    break;

                case "windows":
                case "macos":
                    this.sendAddress = dockerWindowsBridgeAddress;
                    break;

                default:
                    throw new IllegalArgumentException(
                            "The environmental variable's \"HOST_OS\" value is neither \"windows\", \"linux\", or \"macos\"");
            }
            return;
        }


        // Try 2: check host OS by ping (container with no environmental variables)
        try {
            if (InetAddress.getByName(dockerWindowsBridgeAddress).isReachable(5000)) {
                System.out.println("Host OS \"Windows\" or \"MacOs\" detected");
                this.sendAddress = dockerWindowsBridgeAddress;
                return;
            }
        } catch (Exception e) {
            // e.printStackTrace();
        }

        this.sendAddress = dockerLinuxBridgeAddress;
        try {
            if (InetAddress.getByName(dockerLinuxBridgeAddress).isReachable(5000)) {
                System.out.println("Host OS \"Linux\" detected");
                this.sendAddress = dockerLinuxBridgeAddress;
                return;
            }
        } catch (Exception e) {
            // e.printStackTrace();
        }

        throw new IllegalArgumentException(
                "Host OS could not be specified. Please make use of the environmental variable \"HOST_OS\" to set it manually");
    }

    private void debugSettings(String operation) {
        this.operation = operation;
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
