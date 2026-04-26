package com.example.JSON_RPC;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

import com.example.DTOs.JSON_RPC.JsonRpcRequestDto;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class ClientJsonRpcSend {

    private DatagramSocket socket;
    private InetAddress address;
    private int port;
    private Gson gson;

    public ClientJsonRpcSend(InetAddress address, int portToSend) {
        try {
            this.socket = new DatagramSocket();
            this.address = address;
            this.port = portToSend;
            this.gson = new GsonBuilder().serializeNulls().create();
        } catch (SocketException e) {
            e.printStackTrace();
        }
    }

    public <T> void sendRequest(JsonRpcRequestDto<T> request){

        try {
            String json = this.gson.toJson(request);
            byte[] buf = json.getBytes();

            DatagramPacket packet = new DatagramPacket(buf, buf.length, this.address, this.port);

            socket.send(packet);

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
