package com.example.JSON_RPC;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

import com.example.DTOs.JSON_RPC.JsonRpcResponseDTO;
import com.google.gson.Gson;

public class ClientJsonRpcReceive {

    private DatagramSocket socket;
    private byte[] buf = new byte[256];
    private int port;
    private Gson gson = new Gson();

    public ClientJsonRpcReceive(int port) {
        try {
            this.port = port;
            socket = new DatagramSocket(port);
        } catch (SocketException e) {
            e.printStackTrace();
        }
    }

    public JsonRpcResponseDTO getIncomingResponse() {

        JsonRpcResponseDTO response = null;
        DatagramPacket packet = null;

        try {
            packet = new DatagramPacket(buf, buf.length);

            System.out.println("\nWaiting for JSON-RPC response on localhost:" + port + "...");
            socket.receive(packet); // waits until a message is received

            String json = new String(packet.getData(), 0, packet.getLength());
            System.out.println(packet);

            response = gson.fromJson(json, JsonRpcResponseDTO.class);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return response;
    }
}
