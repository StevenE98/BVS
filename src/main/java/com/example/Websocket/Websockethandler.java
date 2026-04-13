@Component
public class MyWebSocketHandler extends TextWebSocketHandler {

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        System.out.println("Websocket Client verbunden: " + session.getId());
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, long costs) throws Exception {
        String message = String.valueOf(costs);
        session.sendMessage(new TextMessage(message));
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        System.out.println("Websocket Client getrennt");
    }
}