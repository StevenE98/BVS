### Websocket als Client starten:  

1. im Browser `F12` Console öffnen:

```javascript
let socket = new WebSocket("ws://localhost:8082");
socket.onopen = () => console.log("Verbunden!");
socket.onmessage = (msg) => console.log("WS:", msg.data);
```

setmaxcost = OperationService(92)

docker run -p 8080:8080 -p 8081:8081/udp -p 8082:8082 rpcserver
