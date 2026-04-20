package com.example.Websockets;

import java.net.URI;

import com.example.DTOs.LimitRequestDTO;
import com.google.gson.Gson;

import jakarta.websocket.ContainerProvider;
import jakarta.websocket.Session;
import jakarta.websocket.WebSocketContainer;

public class WebSocketSender {

    private Session session;
    private final Gson gson = new Gson();
    private final String address = "ws://localhost:8080/limit";

    public void connectAndSendLimit(long limit) throws Exception {
        WebSocketContainer container = ContainerProvider.getWebSocketContainer();

        URI uri = new URI("ws://localhost:8080/limit"); // adjust to your server endpoint

        session = container.connectToServer(WebSocketReceiver.class, uri);

        LimitRequestDTO request = new LimitRequestDTO(limit);
        String json = gson.toJson(request);

        session.getAsyncRemote().sendText(json);

        System.out.println("Sent limit request: " + json);
    }

    public void close() throws Exception {
        if (session != null && session.isOpen()) {
            session.close();
        }
    }
}
