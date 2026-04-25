package com.example.Websocket;  // ← muss mit dem Ordner übereinstimmen

import java.net.InetSocketAddress;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.server.WebSocketServer;

public class WsServer extends WebSocketServer {

    private static final List<WebSocket> sessions = new CopyOnWriteArrayList<>();
    static int port = 8082;

    public WsServer() {
        super(new InetSocketAddress(port));
    }

    @Override
    public void onOpen(WebSocket conn, ClientHandshake handshake) {
        sessions.add(conn);
        System.out.println("WebSocket Client verbunden: " + conn.getRemoteSocketAddress());
    }

    @Override
    public void onMessage(WebSocket conn, String message) {
        System.out.println("Empfangen: " + message);
        conn.send("Echo: " + message);
    }

    @Override
    public void onClose(WebSocket conn, int code, String reason, boolean remote) {
        sessions.remove(conn);
        System.out.println("WebSocket Client getrennt");
    }

    @Override
    public void onError(WebSocket conn, Exception ex) {
        ex.printStackTrace();
    }

    @Override
    public void onStart() {
        System.out.println("WebSocket gestartet auf : " + port);
    }

    public static void sendToAll(String message) {
        for (WebSocket session : sessions) {
            session.send(message);
        }
    }
}