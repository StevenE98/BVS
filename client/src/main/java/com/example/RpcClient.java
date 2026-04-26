package com.example;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.UUID;

import com.example.DTOs.CalculateParamsDto;
import com.example.DTOs.JSON_RPC.JsonRpcRequestDto;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class RpcClient {

    public static String uuid = UUID.nameUUIDFromBytes("4711".getBytes()).toString();

    public static void run() throws Exception {

        Gson gson = new GsonBuilder().serializeNulls().create();

        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress address = InetAddress.getByName("localhost");

            // Request 1: 3 ^ 4
            JsonRpcRequestDto<CalculateParamsDto> r1 = new JsonRpcRequestDto<CalculateParamsDto>("calculate",
                    new CalculateParamsDto("^", 3, 4, uuid), 1);

            // Request 2: 10 + 5
            JsonRpcRequestDto<CalculateParamsDto> r2 = new JsonRpcRequestDto<CalculateParamsDto>("calculate",
                    new CalculateParamsDto("+", 10, 5, uuid), 2);

            // Request 3: 10 / 2, id = null
            JsonRpcRequestDto<CalculateParamsDto> r3 = new JsonRpcRequestDto<CalculateParamsDto>("calculate",
                    new CalculateParamsDto("/", 10, 2, uuid), null);

            String[] requests = { gson.toJson(r1), gson.toJson(r2), gson.toJson(r3) };

            for (String request : requests) {
                // Senden
                byte[] buf = request.getBytes();
                DatagramPacket packet = new DatagramPacket(buf, buf.length, address, 8081);
                socket.send(packet);
                System.out.println("Gesendet:  " + request);

                // Antwort empfangen
                byte[] respBuf = new byte[1024];
                DatagramPacket response = new DatagramPacket(respBuf, respBuf.length);
                socket.receive(response);
                System.out.println("Antwort:   " + new String(response.getData(), 0, response.getLength()));
                System.out.println();
            }
        }
    }
}
