### Websocket als Client starten:  

1. im Browser `F12` Console öffnen:

```javascript
let socket = new WebSocket("ws://localhost:8082/ws");

socket.onopen = () => console.log("Verbunden!");

socket.onmessage = (msg) => console.log("WS:", msg.data);
```

setmaxcost = OperationService(92)