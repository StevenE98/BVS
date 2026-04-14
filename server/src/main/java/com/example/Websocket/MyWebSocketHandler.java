package com.example.Websocket;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Component
public class MyWebSocketHandler extends TextWebSocketHandler {

    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        System.out.println("Websocket Client verbunden: " + session.getId());
    }

    protected void handleTextMessage(WebSocketSession session, long costs) throws Exception {
        String message = String.valueOf(costs);
        session.sendMessage(new TextMessage(message));
    }
    
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        System.out.println("Websocket Client getrennt");
    }
}