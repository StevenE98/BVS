package com.example.JSON_RPC;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;

import com.example.DTOs.JsonRpcResponseDTO;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class ServerJsonRpcSend {
    private DatagramSocket socket;
    private InetAddress address;
    private byte[] buf;
    private int port;
    private Gson gson = new GsonBuilder().serializeNulls().create();

    public ServerJsonRpcSend(String addressToSend, int portToSend) {
        try {
            this.socket = new DatagramSocket();
            this.address = InetAddress.getByName(addressToSend);
            this.port = portToSend;
        } catch (SocketException | UnknownHostException e) {
            e.printStackTrace();
        }
    }

    public void sendResponse(JsonRpcResponseDTO response){

        try {
            String json = this.gson.toJson(response);

            this.buf = json.getBytes();

            DatagramPacket packet = new DatagramPacket(this.buf, this.buf.length, this.address, this.port);

            socket.send(packet);

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
