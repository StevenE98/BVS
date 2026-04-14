package com.example.DTOs;

import java.net.InetAddress;

public class JsonRpcUdpRequestDTO {

    private final JsonRpcRequestDTO requestDto;
    private final InetAddress senderAddress;
    private final int senderPort;

    public JsonRpcUdpRequestDTO(JsonRpcRequestDTO request, InetAddress senderAddress, int senderPort) {
        this.requestDto = request;
        this.senderAddress = senderAddress;
        this.senderPort = senderPort;
    }

    public JsonRpcRequestDTO getRequestDto() { return requestDto; }
    public InetAddress getSenderAddress() { return senderAddress; }
    public int getSenderPort() { return senderPort; }
}
