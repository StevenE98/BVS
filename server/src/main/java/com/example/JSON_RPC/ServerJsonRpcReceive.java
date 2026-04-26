package com.example.JSON_RPC;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

import com.example.DTOs.JsonRpcRequestDTO;
import com.example.DTOs.JsonRpcUdpRequestDTO;
import com.google.gson.Gson;

public class ServerJsonRpcReceive {

    private DatagramSocket socket;
    private byte[] buf = new byte[256];
    private int port;
    private Gson gson = new Gson();

    public ServerJsonRpcReceive(int port) {
        try {
            this.port = port;
            socket = new DatagramSocket(port);
        } catch (SocketException e) {
            e.printStackTrace();
        }
    }

    public JsonRpcUdpRequestDTO getIncomingRequest(){

        JsonRpcRequestDTO request = null;
        DatagramPacket packet = null;
        
        try {
            packet = new DatagramPacket(buf, buf.length);

            System.out.println("\nWaiting for JSON-RPC request on localhost:" + port + "...");
            socket.receive(packet); // waits until a message is received

            String json = new String(packet.getData(), 0, packet.getLength());
            System.out.println(packet);

            request = gson.fromJson(json, JsonRpcRequestDTO.class);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return new JsonRpcUdpRequestDTO(request, packet.getAddress(), packet.getPort());
    }

}
